package m2gdil.ugb.sat.web.rest;

import static m2gdil.ugb.sat.domain.AutresRessourcesAsserts.*;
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
import m2gdil.ugb.sat.domain.AutresRessources;
import m2gdil.ugb.sat.repository.AutresRessourcesRepository;
import m2gdil.ugb.sat.service.dto.AutresRessourcesDTO;
import m2gdil.ugb.sat.service.mapper.AutresRessourcesMapper;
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
 * Integration tests for the {@link AutresRessourcesResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AutresRessourcesResourceIT {

    private static final String DEFAULT_LIENS = "AAAAAAAAAA";
    private static final String UPDATED_LIENS = "BBBBBBBBBB";

    private static final String DEFAULT_FICHIERS = "AAAAAAAAAA";
    private static final String UPDATED_FICHIERS = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/autres-ressources";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AutresRessourcesRepository autresRessourcesRepository;

    @Autowired
    private AutresRessourcesMapper autresRessourcesMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAutresRessourcesMockMvc;

    private AutresRessources autresRessources;

    private AutresRessources insertedAutresRessources;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AutresRessources createEntity() {
        return new AutresRessources().liens(DEFAULT_LIENS).fichiers(DEFAULT_FICHIERS);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AutresRessources createUpdatedEntity() {
        return new AutresRessources().liens(UPDATED_LIENS).fichiers(UPDATED_FICHIERS);
    }

    @BeforeEach
    void initTest() {
        autresRessources = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAutresRessources != null) {
            autresRessourcesRepository.delete(insertedAutresRessources);
            insertedAutresRessources = null;
        }
    }

    @Test
    @Transactional
    void createAutresRessources() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AutresRessources
        AutresRessourcesDTO autresRessourcesDTO = autresRessourcesMapper.toDto(autresRessources);
        var returnedAutresRessourcesDTO = om.readValue(
            restAutresRessourcesMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(autresRessourcesDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AutresRessourcesDTO.class
        );

        // Validate the AutresRessources in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAutresRessources = autresRessourcesMapper.toEntity(returnedAutresRessourcesDTO);
        assertAutresRessourcesUpdatableFieldsEquals(returnedAutresRessources, getPersistedAutresRessources(returnedAutresRessources));

        insertedAutresRessources = returnedAutresRessources;
    }

    @Test
    @Transactional
    void createAutresRessourcesWithExistingId() throws Exception {
        // Create the AutresRessources with an existing ID
        autresRessources.setId(1L);
        AutresRessourcesDTO autresRessourcesDTO = autresRessourcesMapper.toDto(autresRessources);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAutresRessourcesMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(autresRessourcesDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AutresRessources in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAutresRessources() throws Exception {
        // Initialize the database
        insertedAutresRessources = autresRessourcesRepository.saveAndFlush(autresRessources);

        // Get all the autresRessourcesList
        restAutresRessourcesMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(autresRessources.getId().intValue())))
            .andExpect(jsonPath("$.[*].liens").value(hasItem(DEFAULT_LIENS)))
            .andExpect(jsonPath("$.[*].fichiers").value(hasItem(DEFAULT_FICHIERS)));
    }

    @Test
    @Transactional
    void getAutresRessources() throws Exception {
        // Initialize the database
        insertedAutresRessources = autresRessourcesRepository.saveAndFlush(autresRessources);

        // Get the autresRessources
        restAutresRessourcesMockMvc
            .perform(get(ENTITY_API_URL_ID, autresRessources.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(autresRessources.getId().intValue()))
            .andExpect(jsonPath("$.liens").value(DEFAULT_LIENS))
            .andExpect(jsonPath("$.fichiers").value(DEFAULT_FICHIERS));
    }

    @Test
    @Transactional
    void getNonExistingAutresRessources() throws Exception {
        // Get the autresRessources
        restAutresRessourcesMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAutresRessources() throws Exception {
        // Initialize the database
        insertedAutresRessources = autresRessourcesRepository.saveAndFlush(autresRessources);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the autresRessources
        AutresRessources updatedAutresRessources = autresRessourcesRepository.findById(autresRessources.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAutresRessources are not directly saved in db
        em.detach(updatedAutresRessources);
        updatedAutresRessources.liens(UPDATED_LIENS).fichiers(UPDATED_FICHIERS);
        AutresRessourcesDTO autresRessourcesDTO = autresRessourcesMapper.toDto(updatedAutresRessources);

        restAutresRessourcesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, autresRessourcesDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(autresRessourcesDTO))
            )
            .andExpect(status().isOk());

        // Validate the AutresRessources in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAutresRessourcesToMatchAllProperties(updatedAutresRessources);
    }

    @Test
    @Transactional
    void putNonExistingAutresRessources() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        autresRessources.setId(longCount.incrementAndGet());

        // Create the AutresRessources
        AutresRessourcesDTO autresRessourcesDTO = autresRessourcesMapper.toDto(autresRessources);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAutresRessourcesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, autresRessourcesDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(autresRessourcesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AutresRessources in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAutresRessources() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        autresRessources.setId(longCount.incrementAndGet());

        // Create the AutresRessources
        AutresRessourcesDTO autresRessourcesDTO = autresRessourcesMapper.toDto(autresRessources);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAutresRessourcesMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(autresRessourcesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AutresRessources in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAutresRessources() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        autresRessources.setId(longCount.incrementAndGet());

        // Create the AutresRessources
        AutresRessourcesDTO autresRessourcesDTO = autresRessourcesMapper.toDto(autresRessources);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAutresRessourcesMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(autresRessourcesDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AutresRessources in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAutresRessourcesWithPatch() throws Exception {
        // Initialize the database
        insertedAutresRessources = autresRessourcesRepository.saveAndFlush(autresRessources);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the autresRessources using partial update
        AutresRessources partialUpdatedAutresRessources = new AutresRessources();
        partialUpdatedAutresRessources.setId(autresRessources.getId());

        partialUpdatedAutresRessources.fichiers(UPDATED_FICHIERS);

        restAutresRessourcesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAutresRessources.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAutresRessources))
            )
            .andExpect(status().isOk());

        // Validate the AutresRessources in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAutresRessourcesUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAutresRessources, autresRessources),
            getPersistedAutresRessources(autresRessources)
        );
    }

    @Test
    @Transactional
    void fullUpdateAutresRessourcesWithPatch() throws Exception {
        // Initialize the database
        insertedAutresRessources = autresRessourcesRepository.saveAndFlush(autresRessources);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the autresRessources using partial update
        AutresRessources partialUpdatedAutresRessources = new AutresRessources();
        partialUpdatedAutresRessources.setId(autresRessources.getId());

        partialUpdatedAutresRessources.liens(UPDATED_LIENS).fichiers(UPDATED_FICHIERS);

        restAutresRessourcesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAutresRessources.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAutresRessources))
            )
            .andExpect(status().isOk());

        // Validate the AutresRessources in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAutresRessourcesUpdatableFieldsEquals(
            partialUpdatedAutresRessources,
            getPersistedAutresRessources(partialUpdatedAutresRessources)
        );
    }

    @Test
    @Transactional
    void patchNonExistingAutresRessources() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        autresRessources.setId(longCount.incrementAndGet());

        // Create the AutresRessources
        AutresRessourcesDTO autresRessourcesDTO = autresRessourcesMapper.toDto(autresRessources);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAutresRessourcesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, autresRessourcesDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(autresRessourcesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AutresRessources in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAutresRessources() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        autresRessources.setId(longCount.incrementAndGet());

        // Create the AutresRessources
        AutresRessourcesDTO autresRessourcesDTO = autresRessourcesMapper.toDto(autresRessources);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAutresRessourcesMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(autresRessourcesDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AutresRessources in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAutresRessources() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        autresRessources.setId(longCount.incrementAndGet());

        // Create the AutresRessources
        AutresRessourcesDTO autresRessourcesDTO = autresRessourcesMapper.toDto(autresRessources);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAutresRessourcesMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(autresRessourcesDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AutresRessources in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAutresRessources() throws Exception {
        // Initialize the database
        insertedAutresRessources = autresRessourcesRepository.saveAndFlush(autresRessources);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the autresRessources
        restAutresRessourcesMockMvc
            .perform(delete(ENTITY_API_URL_ID, autresRessources.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return autresRessourcesRepository.count();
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

    protected AutresRessources getPersistedAutresRessources(AutresRessources autresRessources) {
        return autresRessourcesRepository.findById(autresRessources.getId()).orElseThrow();
    }

    protected void assertPersistedAutresRessourcesToMatchAllProperties(AutresRessources expectedAutresRessources) {
        assertAutresRessourcesAllPropertiesEquals(expectedAutresRessources, getPersistedAutresRessources(expectedAutresRessources));
    }

    protected void assertPersistedAutresRessourcesToMatchUpdatableProperties(AutresRessources expectedAutresRessources) {
        assertAutresRessourcesAllUpdatablePropertiesEquals(
            expectedAutresRessources,
            getPersistedAutresRessources(expectedAutresRessources)
        );
    }
}
