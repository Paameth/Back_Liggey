package m2gdil.ugb.sat.web.rest;

import static m2gdil.ugb.sat.domain.CompetencesAsserts.*;
import static m2gdil.ugb.sat.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import m2gdil.ugb.sat.IntegrationTest;
import m2gdil.ugb.sat.domain.Competences;
import m2gdil.ugb.sat.repository.CompetencesRepository;
import m2gdil.ugb.sat.service.dto.CompetencesDTO;
import m2gdil.ugb.sat.service.mapper.CompetencesMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link CompetencesResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class CompetencesResourceIT {

    private static final String DEFAULT_NOM_COMPETENCE = "AAAAAAAAAA";
    private static final String UPDATED_NOM_COMPETENCE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/competences";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CompetencesRepository competencesRepository;

    @Autowired
    private CompetencesMapper competencesMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCompetencesMockMvc;

    private Competences competences;

    private Competences insertedCompetences;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Competences createEntity() {
        return new Competences().nomCompetence(DEFAULT_NOM_COMPETENCE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Competences createUpdatedEntity() {
        return new Competences().nomCompetence(UPDATED_NOM_COMPETENCE);
    }

    @BeforeEach
    void initTest() {
        competences = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedCompetences != null) {
            competencesRepository.delete(insertedCompetences);
            insertedCompetences = null;
        }
    }

    @Test
    @Transactional
    void createCompetences() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Competences
        CompetencesDTO competencesDTO = competencesMapper.toDto(competences);
        var returnedCompetencesDTO = om.readValue(
            restCompetencesMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(competencesDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CompetencesDTO.class
        );

        // Validate the Competences in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCompetences = competencesMapper.toEntity(returnedCompetencesDTO);
        assertCompetencesUpdatableFieldsEquals(returnedCompetences, getPersistedCompetences(returnedCompetences));

        insertedCompetences = returnedCompetences;
    }

    @Test
    @Transactional
    void createCompetencesWithExistingId() throws Exception {
        // Create the Competences with an existing ID
        competences.setId(1L);
        CompetencesDTO competencesDTO = competencesMapper.toDto(competences);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCompetencesMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(competencesDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Competences in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllCompetences() throws Exception {
        // Initialize the database
        insertedCompetences = competencesRepository.saveAndFlush(competences);

        // Get all the competencesList
        restCompetencesMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(competences.getId().intValue())))
            .andExpect(jsonPath("$.[*].nomCompetence").value(hasItem(DEFAULT_NOM_COMPETENCE)));
    }

    @Test
    @Transactional
    void getCompetences() throws Exception {
        // Initialize the database
        insertedCompetences = competencesRepository.saveAndFlush(competences);

        // Get the competences
        restCompetencesMockMvc
            .perform(get(ENTITY_API_URL_ID, competences.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(competences.getId().intValue()))
            .andExpect(jsonPath("$.nomCompetence").value(DEFAULT_NOM_COMPETENCE));
    }

    @Test
    @Transactional
    void getNonExistingCompetences() throws Exception {
        // Get the competences
        restCompetencesMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCompetences() throws Exception {
        // Initialize the database
        insertedCompetences = competencesRepository.saveAndFlush(competences);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the competences
        Competences updatedCompetences = competencesRepository.findById(competences.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCompetences are not directly saved in db
        em.detach(updatedCompetences);
        updatedCompetences.nomCompetence(UPDATED_NOM_COMPETENCE);
        CompetencesDTO competencesDTO = competencesMapper.toDto(updatedCompetences);

        restCompetencesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, competencesDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(competencesDTO))
            )
            .andExpect(status().isOk());

        // Validate the Competences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCompetencesToMatchAllProperties(updatedCompetences);
    }

    @Test
    @Transactional
    void putNonExistingCompetences() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        competences.setId(longCount.incrementAndGet());

        // Create the Competences
        CompetencesDTO competencesDTO = competencesMapper.toDto(competences);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCompetencesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, competencesDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(competencesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Competences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCompetences() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        competences.setId(longCount.incrementAndGet());

        // Create the Competences
        CompetencesDTO competencesDTO = competencesMapper.toDto(competences);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCompetencesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(competencesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Competences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCompetences() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        competences.setId(longCount.incrementAndGet());

        // Create the Competences
        CompetencesDTO competencesDTO = competencesMapper.toDto(competences);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCompetencesMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(competencesDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Competences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCompetencesWithPatch() throws Exception {
        // Initialize the database
        insertedCompetences = competencesRepository.saveAndFlush(competences);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the competences using partial update
        Competences partialUpdatedCompetences = new Competences();
        partialUpdatedCompetences.setId(competences.getId());

        restCompetencesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCompetences.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCompetences))
            )
            .andExpect(status().isOk());

        // Validate the Competences in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCompetencesUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCompetences, competences),
            getPersistedCompetences(competences)
        );
    }

    @Test
    @Transactional
    void fullUpdateCompetencesWithPatch() throws Exception {
        // Initialize the database
        insertedCompetences = competencesRepository.saveAndFlush(competences);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the competences using partial update
        Competences partialUpdatedCompetences = new Competences();
        partialUpdatedCompetences.setId(competences.getId());

        partialUpdatedCompetences.nomCompetence(UPDATED_NOM_COMPETENCE);

        restCompetencesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCompetences.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCompetences))
            )
            .andExpect(status().isOk());

        // Validate the Competences in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCompetencesUpdatableFieldsEquals(partialUpdatedCompetences, getPersistedCompetences(partialUpdatedCompetences));
    }

    @Test
    @Transactional
    void patchNonExistingCompetences() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        competences.setId(longCount.incrementAndGet());

        // Create the Competences
        CompetencesDTO competencesDTO = competencesMapper.toDto(competences);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCompetencesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, competencesDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(competencesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Competences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCompetences() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        competences.setId(longCount.incrementAndGet());

        // Create the Competences
        CompetencesDTO competencesDTO = competencesMapper.toDto(competences);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCompetencesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(competencesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Competences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCompetences() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        competences.setId(longCount.incrementAndGet());

        // Create the Competences
        CompetencesDTO competencesDTO = competencesMapper.toDto(competences);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCompetencesMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(competencesDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Competences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCompetences() throws Exception {
        // Initialize the database
        insertedCompetences = competencesRepository.saveAndFlush(competences);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the competences
        restCompetencesMockMvc
            .perform(delete(ENTITY_API_URL_ID, competences.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return competencesRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected Competences getPersistedCompetences(Competences competences) {
        return competencesRepository.findById(competences.getId()).orElseThrow();
    }

    protected void assertPersistedCompetencesToMatchAllProperties(Competences expectedCompetences) {
        assertCompetencesAllPropertiesEquals(expectedCompetences, getPersistedCompetences(expectedCompetences));
    }

    protected void assertPersistedCompetencesToMatchUpdatableProperties(Competences expectedCompetences) {
        assertCompetencesAllUpdatablePropertiesEquals(expectedCompetences, getPersistedCompetences(expectedCompetences));
    }
}
