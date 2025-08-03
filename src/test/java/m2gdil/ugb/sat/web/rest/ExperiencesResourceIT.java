package m2gdil.ugb.sat.web.rest;

import static m2gdil.ugb.sat.domain.ExperiencesAsserts.*;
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
import m2gdil.ugb.sat.domain.Experiences;
import m2gdil.ugb.sat.domain.enumeration.TypeContrat;
import m2gdil.ugb.sat.repository.ExperiencesRepository;
import m2gdil.ugb.sat.service.dto.ExperiencesDTO;
import m2gdil.ugb.sat.service.mapper.ExperiencesMapper;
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
 * Integration tests for the {@link ExperiencesResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ExperiencesResourceIT {

    private static final String DEFAULT_POSTE = "AAAAAAAAAA";
    private static final String UPDATED_POSTE = "BBBBBBBBBB";

    private static final String DEFAULT_VILLE = "AAAAAAAAAA";
    private static final String UPDATED_VILLE = "BBBBBBBBBB";

    private static final TypeContrat DEFAULT_TYPE_CONTRAT = TypeContrat.STAGE;
    private static final TypeContrat UPDATED_TYPE_CONTRAT = TypeContrat.CDD;

    private static final String DEFAULT_ENTREPRISE = "AAAAAAAAAA";
    private static final String UPDATED_ENTREPRISE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/experiences";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ExperiencesRepository experiencesRepository;

    @Autowired
    private ExperiencesMapper experiencesMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restExperiencesMockMvc;

    private Experiences experiences;

    private Experiences insertedExperiences;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Experiences createEntity() {
        return new Experiences().poste(DEFAULT_POSTE).ville(DEFAULT_VILLE).typeContrat(DEFAULT_TYPE_CONTRAT).entreprise(DEFAULT_ENTREPRISE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Experiences createUpdatedEntity() {
        return new Experiences().poste(UPDATED_POSTE).ville(UPDATED_VILLE).typeContrat(UPDATED_TYPE_CONTRAT).entreprise(UPDATED_ENTREPRISE);
    }

    @BeforeEach
    void initTest() {
        experiences = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedExperiences != null) {
            experiencesRepository.delete(insertedExperiences);
            insertedExperiences = null;
        }
    }

    @Test
    @Transactional
    void createExperiences() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Experiences
        ExperiencesDTO experiencesDTO = experiencesMapper.toDto(experiences);
        var returnedExperiencesDTO = om.readValue(
            restExperiencesMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(experiencesDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ExperiencesDTO.class
        );

        // Validate the Experiences in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedExperiences = experiencesMapper.toEntity(returnedExperiencesDTO);
        assertExperiencesUpdatableFieldsEquals(returnedExperiences, getPersistedExperiences(returnedExperiences));

        insertedExperiences = returnedExperiences;
    }

    @Test
    @Transactional
    void createExperiencesWithExistingId() throws Exception {
        // Create the Experiences with an existing ID
        experiences.setId(1L);
        ExperiencesDTO experiencesDTO = experiencesMapper.toDto(experiences);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restExperiencesMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(experiencesDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Experiences in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPosteIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        experiences.setPoste(null);

        // Create the Experiences, which fails.
        ExperiencesDTO experiencesDTO = experiencesMapper.toDto(experiences);

        restExperiencesMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(experiencesDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkVilleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        experiences.setVille(null);

        // Create the Experiences, which fails.
        ExperiencesDTO experiencesDTO = experiencesMapper.toDto(experiences);

        restExperiencesMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(experiencesDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEntrepriseIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        experiences.setEntreprise(null);

        // Create the Experiences, which fails.
        ExperiencesDTO experiencesDTO = experiencesMapper.toDto(experiences);

        restExperiencesMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(experiencesDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllExperiences() throws Exception {
        // Initialize the database
        insertedExperiences = experiencesRepository.saveAndFlush(experiences);

        // Get all the experiencesList
        restExperiencesMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(experiences.getId().intValue())))
            .andExpect(jsonPath("$.[*].poste").value(hasItem(DEFAULT_POSTE)))
            .andExpect(jsonPath("$.[*].ville").value(hasItem(DEFAULT_VILLE)))
            .andExpect(jsonPath("$.[*].typeContrat").value(hasItem(DEFAULT_TYPE_CONTRAT.toString())))
            .andExpect(jsonPath("$.[*].entreprise").value(hasItem(DEFAULT_ENTREPRISE)));
    }

    @Test
    @Transactional
    void getExperiences() throws Exception {
        // Initialize the database
        insertedExperiences = experiencesRepository.saveAndFlush(experiences);

        // Get the experiences
        restExperiencesMockMvc
            .perform(get(ENTITY_API_URL_ID, experiences.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(experiences.getId().intValue()))
            .andExpect(jsonPath("$.poste").value(DEFAULT_POSTE))
            .andExpect(jsonPath("$.ville").value(DEFAULT_VILLE))
            .andExpect(jsonPath("$.typeContrat").value(DEFAULT_TYPE_CONTRAT.toString()))
            .andExpect(jsonPath("$.entreprise").value(DEFAULT_ENTREPRISE));
    }

    @Test
    @Transactional
    void getNonExistingExperiences() throws Exception {
        // Get the experiences
        restExperiencesMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingExperiences() throws Exception {
        // Initialize the database
        insertedExperiences = experiencesRepository.saveAndFlush(experiences);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the experiences
        Experiences updatedExperiences = experiencesRepository.findById(experiences.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedExperiences are not directly saved in db
        em.detach(updatedExperiences);
        updatedExperiences.poste(UPDATED_POSTE).ville(UPDATED_VILLE).typeContrat(UPDATED_TYPE_CONTRAT).entreprise(UPDATED_ENTREPRISE);
        ExperiencesDTO experiencesDTO = experiencesMapper.toDto(updatedExperiences);

        restExperiencesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, experiencesDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(experiencesDTO))
            )
            .andExpect(status().isOk());

        // Validate the Experiences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedExperiencesToMatchAllProperties(updatedExperiences);
    }

    @Test
    @Transactional
    void putNonExistingExperiences() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        experiences.setId(longCount.incrementAndGet());

        // Create the Experiences
        ExperiencesDTO experiencesDTO = experiencesMapper.toDto(experiences);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restExperiencesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, experiencesDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(experiencesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Experiences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchExperiences() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        experiences.setId(longCount.incrementAndGet());

        // Create the Experiences
        ExperiencesDTO experiencesDTO = experiencesMapper.toDto(experiences);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restExperiencesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(experiencesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Experiences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamExperiences() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        experiences.setId(longCount.incrementAndGet());

        // Create the Experiences
        ExperiencesDTO experiencesDTO = experiencesMapper.toDto(experiences);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restExperiencesMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(experiencesDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Experiences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateExperiencesWithPatch() throws Exception {
        // Initialize the database
        insertedExperiences = experiencesRepository.saveAndFlush(experiences);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the experiences using partial update
        Experiences partialUpdatedExperiences = new Experiences();
        partialUpdatedExperiences.setId(experiences.getId());

        partialUpdatedExperiences.typeContrat(UPDATED_TYPE_CONTRAT).entreprise(UPDATED_ENTREPRISE);

        restExperiencesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedExperiences.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedExperiences))
            )
            .andExpect(status().isOk());

        // Validate the Experiences in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertExperiencesUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedExperiences, experiences),
            getPersistedExperiences(experiences)
        );
    }

    @Test
    @Transactional
    void fullUpdateExperiencesWithPatch() throws Exception {
        // Initialize the database
        insertedExperiences = experiencesRepository.saveAndFlush(experiences);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the experiences using partial update
        Experiences partialUpdatedExperiences = new Experiences();
        partialUpdatedExperiences.setId(experiences.getId());

        partialUpdatedExperiences
            .poste(UPDATED_POSTE)
            .ville(UPDATED_VILLE)
            .typeContrat(UPDATED_TYPE_CONTRAT)
            .entreprise(UPDATED_ENTREPRISE);

        restExperiencesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedExperiences.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedExperiences))
            )
            .andExpect(status().isOk());

        // Validate the Experiences in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertExperiencesUpdatableFieldsEquals(partialUpdatedExperiences, getPersistedExperiences(partialUpdatedExperiences));
    }

    @Test
    @Transactional
    void patchNonExistingExperiences() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        experiences.setId(longCount.incrementAndGet());

        // Create the Experiences
        ExperiencesDTO experiencesDTO = experiencesMapper.toDto(experiences);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restExperiencesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, experiencesDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(experiencesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Experiences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchExperiences() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        experiences.setId(longCount.incrementAndGet());

        // Create the Experiences
        ExperiencesDTO experiencesDTO = experiencesMapper.toDto(experiences);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restExperiencesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(experiencesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Experiences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamExperiences() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        experiences.setId(longCount.incrementAndGet());

        // Create the Experiences
        ExperiencesDTO experiencesDTO = experiencesMapper.toDto(experiences);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restExperiencesMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(experiencesDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Experiences in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteExperiences() throws Exception {
        // Initialize the database
        insertedExperiences = experiencesRepository.saveAndFlush(experiences);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the experiences
        restExperiencesMockMvc
            .perform(delete(ENTITY_API_URL_ID, experiences.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return experiencesRepository.count();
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

    protected Experiences getPersistedExperiences(Experiences experiences) {
        return experiencesRepository.findById(experiences.getId()).orElseThrow();
    }

    protected void assertPersistedExperiencesToMatchAllProperties(Experiences expectedExperiences) {
        assertExperiencesAllPropertiesEquals(expectedExperiences, getPersistedExperiences(expectedExperiences));
    }

    protected void assertPersistedExperiencesToMatchUpdatableProperties(Experiences expectedExperiences) {
        assertExperiencesAllUpdatablePropertiesEquals(expectedExperiences, getPersistedExperiences(expectedExperiences));
    }
}
