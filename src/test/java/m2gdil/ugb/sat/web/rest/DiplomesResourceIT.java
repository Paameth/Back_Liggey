package m2gdil.ugb.sat.web.rest;

import static m2gdil.ugb.sat.domain.DiplomesAsserts.*;
import static m2gdil.ugb.sat.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import m2gdil.ugb.sat.IntegrationTest;
import m2gdil.ugb.sat.domain.Diplomes;
import m2gdil.ugb.sat.repository.DiplomesRepository;
import m2gdil.ugb.sat.service.dto.DiplomesDTO;
import m2gdil.ugb.sat.service.mapper.DiplomesMapper;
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
 * Integration tests for the {@link DiplomesResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class DiplomesResourceIT {

    private static final String DEFAULT_INTITULE_DIPLOME = "AAAAAAAAAA";
    private static final String UPDATED_INTITULE_DIPLOME = "BBBBBBBBBB";

    private static final String DEFAULT_NIVEAU = "AAAAAAAAAA";
    private static final String UPDATED_NIVEAU = "BBBBBBBBBB";

    private static final String DEFAULT_ETABLISSEMENT = "AAAAAAAAAA";
    private static final String UPDATED_ETABLISSEMENT = "BBBBBBBBBB";

    private static final Instant DEFAULT_DATE_DEBUT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_DEBUT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_DATE_FIN = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_FIN = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/diplomes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DiplomesRepository diplomesRepository;

    @Autowired
    private DiplomesMapper diplomesMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDiplomesMockMvc;

    private Diplomes diplomes;

    private Diplomes insertedDiplomes;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Diplomes createEntity() {
        return new Diplomes()
            .intituleDiplome(DEFAULT_INTITULE_DIPLOME)
            .niveau(DEFAULT_NIVEAU)
            .etablissement(DEFAULT_ETABLISSEMENT)
            .dateDebut(DEFAULT_DATE_DEBUT)
            .dateFin(DEFAULT_DATE_FIN);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Diplomes createUpdatedEntity() {
        return new Diplomes()
            .intituleDiplome(UPDATED_INTITULE_DIPLOME)
            .niveau(UPDATED_NIVEAU)
            .etablissement(UPDATED_ETABLISSEMENT)
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN);
    }

    @BeforeEach
    void initTest() {
        diplomes = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDiplomes != null) {
            diplomesRepository.delete(insertedDiplomes);
            insertedDiplomes = null;
        }
    }

    @Test
    @Transactional
    void createDiplomes() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Diplomes
        DiplomesDTO diplomesDTO = diplomesMapper.toDto(diplomes);
        var returnedDiplomesDTO = om.readValue(
            restDiplomesMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(diplomesDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DiplomesDTO.class
        );

        // Validate the Diplomes in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDiplomes = diplomesMapper.toEntity(returnedDiplomesDTO);
        assertDiplomesUpdatableFieldsEquals(returnedDiplomes, getPersistedDiplomes(returnedDiplomes));

        insertedDiplomes = returnedDiplomes;
    }

    @Test
    @Transactional
    void createDiplomesWithExistingId() throws Exception {
        // Create the Diplomes with an existing ID
        diplomes.setId(1L);
        DiplomesDTO diplomesDTO = diplomesMapper.toDto(diplomes);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDiplomesMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(diplomesDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Diplomes in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllDiplomes() throws Exception {
        // Initialize the database
        insertedDiplomes = diplomesRepository.saveAndFlush(diplomes);

        // Get all the diplomesList
        restDiplomesMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(diplomes.getId().intValue())))
            .andExpect(jsonPath("$.[*].intituleDiplome").value(hasItem(DEFAULT_INTITULE_DIPLOME)))
            .andExpect(jsonPath("$.[*].niveau").value(hasItem(DEFAULT_NIVEAU)))
            .andExpect(jsonPath("$.[*].etablissement").value(hasItem(DEFAULT_ETABLISSEMENT)))
            .andExpect(jsonPath("$.[*].dateDebut").value(hasItem(DEFAULT_DATE_DEBUT.toString())))
            .andExpect(jsonPath("$.[*].dateFin").value(hasItem(DEFAULT_DATE_FIN.toString())));
    }

    @Test
    @Transactional
    void getDiplomes() throws Exception {
        // Initialize the database
        insertedDiplomes = diplomesRepository.saveAndFlush(diplomes);

        // Get the diplomes
        restDiplomesMockMvc
            .perform(get(ENTITY_API_URL_ID, diplomes.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(diplomes.getId().intValue()))
            .andExpect(jsonPath("$.intituleDiplome").value(DEFAULT_INTITULE_DIPLOME))
            .andExpect(jsonPath("$.niveau").value(DEFAULT_NIVEAU))
            .andExpect(jsonPath("$.etablissement").value(DEFAULT_ETABLISSEMENT))
            .andExpect(jsonPath("$.dateDebut").value(DEFAULT_DATE_DEBUT.toString()))
            .andExpect(jsonPath("$.dateFin").value(DEFAULT_DATE_FIN.toString()));
    }

    @Test
    @Transactional
    void getNonExistingDiplomes() throws Exception {
        // Get the diplomes
        restDiplomesMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDiplomes() throws Exception {
        // Initialize the database
        insertedDiplomes = diplomesRepository.saveAndFlush(diplomes);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the diplomes
        Diplomes updatedDiplomes = diplomesRepository.findById(diplomes.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDiplomes are not directly saved in db
        em.detach(updatedDiplomes);
        updatedDiplomes
            .intituleDiplome(UPDATED_INTITULE_DIPLOME)
            .niveau(UPDATED_NIVEAU)
            .etablissement(UPDATED_ETABLISSEMENT)
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN);
        DiplomesDTO diplomesDTO = diplomesMapper.toDto(updatedDiplomes);

        restDiplomesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, diplomesDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(diplomesDTO))
            )
            .andExpect(status().isOk());

        // Validate the Diplomes in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDiplomesToMatchAllProperties(updatedDiplomes);
    }

    @Test
    @Transactional
    void putNonExistingDiplomes() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        diplomes.setId(longCount.incrementAndGet());

        // Create the Diplomes
        DiplomesDTO diplomesDTO = diplomesMapper.toDto(diplomes);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDiplomesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, diplomesDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(diplomesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Diplomes in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDiplomes() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        diplomes.setId(longCount.incrementAndGet());

        // Create the Diplomes
        DiplomesDTO diplomesDTO = diplomesMapper.toDto(diplomes);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDiplomesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(diplomesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Diplomes in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDiplomes() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        diplomes.setId(longCount.incrementAndGet());

        // Create the Diplomes
        DiplomesDTO diplomesDTO = diplomesMapper.toDto(diplomes);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDiplomesMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(diplomesDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Diplomes in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDiplomesWithPatch() throws Exception {
        // Initialize the database
        insertedDiplomes = diplomesRepository.saveAndFlush(diplomes);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the diplomes using partial update
        Diplomes partialUpdatedDiplomes = new Diplomes();
        partialUpdatedDiplomes.setId(diplomes.getId());

        partialUpdatedDiplomes.etablissement(UPDATED_ETABLISSEMENT).dateDebut(UPDATED_DATE_DEBUT);

        restDiplomesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDiplomes.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDiplomes))
            )
            .andExpect(status().isOk());

        // Validate the Diplomes in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDiplomesUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedDiplomes, diplomes), getPersistedDiplomes(diplomes));
    }

    @Test
    @Transactional
    void fullUpdateDiplomesWithPatch() throws Exception {
        // Initialize the database
        insertedDiplomes = diplomesRepository.saveAndFlush(diplomes);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the diplomes using partial update
        Diplomes partialUpdatedDiplomes = new Diplomes();
        partialUpdatedDiplomes.setId(diplomes.getId());

        partialUpdatedDiplomes
            .intituleDiplome(UPDATED_INTITULE_DIPLOME)
            .niveau(UPDATED_NIVEAU)
            .etablissement(UPDATED_ETABLISSEMENT)
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN);

        restDiplomesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDiplomes.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDiplomes))
            )
            .andExpect(status().isOk());

        // Validate the Diplomes in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDiplomesUpdatableFieldsEquals(partialUpdatedDiplomes, getPersistedDiplomes(partialUpdatedDiplomes));
    }

    @Test
    @Transactional
    void patchNonExistingDiplomes() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        diplomes.setId(longCount.incrementAndGet());

        // Create the Diplomes
        DiplomesDTO diplomesDTO = diplomesMapper.toDto(diplomes);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDiplomesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, diplomesDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(diplomesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Diplomes in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDiplomes() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        diplomes.setId(longCount.incrementAndGet());

        // Create the Diplomes
        DiplomesDTO diplomesDTO = diplomesMapper.toDto(diplomes);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDiplomesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(diplomesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Diplomes in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDiplomes() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        diplomes.setId(longCount.incrementAndGet());

        // Create the Diplomes
        DiplomesDTO diplomesDTO = diplomesMapper.toDto(diplomes);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDiplomesMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(diplomesDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Diplomes in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDiplomes() throws Exception {
        // Initialize the database
        insertedDiplomes = diplomesRepository.saveAndFlush(diplomes);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the diplomes
        restDiplomesMockMvc
            .perform(delete(ENTITY_API_URL_ID, diplomes.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return diplomesRepository.count();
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

    protected Diplomes getPersistedDiplomes(Diplomes diplomes) {
        return diplomesRepository.findById(diplomes.getId()).orElseThrow();
    }

    protected void assertPersistedDiplomesToMatchAllProperties(Diplomes expectedDiplomes) {
        assertDiplomesAllPropertiesEquals(expectedDiplomes, getPersistedDiplomes(expectedDiplomes));
    }

    protected void assertPersistedDiplomesToMatchUpdatableProperties(Diplomes expectedDiplomes) {
        assertDiplomesAllUpdatablePropertiesEquals(expectedDiplomes, getPersistedDiplomes(expectedDiplomes));
    }
}
