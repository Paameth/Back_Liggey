package m2gdil.ugb.sat.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import m2gdil.ugb.sat.repository.CompetencesRepository;
import m2gdil.ugb.sat.service.CompetencesService;
import m2gdil.ugb.sat.service.dto.CompetencesDTO;
import m2gdil.ugb.sat.web.rest.errors.BadRequestAlertException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link m2gdil.ugb.sat.domain.Competences}.
 */
@RestController
@RequestMapping("/api/competences")
public class CompetencesResource {

    private static final Logger LOG = LoggerFactory.getLogger(CompetencesResource.class);

    private static final String ENTITY_NAME = "competences";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final CompetencesService competencesService;

    private final CompetencesRepository competencesRepository;

    public CompetencesResource(CompetencesService competencesService, CompetencesRepository competencesRepository) {
        this.competencesService = competencesService;
        this.competencesRepository = competencesRepository;
    }

    /**
     * {@code POST  /competences} : Create a new competences.
     *
     * @param competencesDTO the competencesDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new competencesDTO, or with status {@code 400 (Bad Request)} if the competences has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<CompetencesDTO> createCompetences(@RequestBody CompetencesDTO competencesDTO) throws URISyntaxException {
        LOG.debug("REST request to save Competences : {}", competencesDTO);
        if (competencesDTO.getId() != null) {
            throw new BadRequestAlertException("A new competences cannot already have an ID", ENTITY_NAME, "idexists");
        }
        competencesDTO = competencesService.save(competencesDTO);
        return ResponseEntity.created(new URI("/api/competences/" + competencesDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, competencesDTO.getId().toString()))
            .body(competencesDTO);
    }

    /**
     * {@code PUT  /competences/:id} : Updates an existing competences.
     *
     * @param id the id of the competencesDTO to save.
     * @param competencesDTO the competencesDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated competencesDTO,
     * or with status {@code 400 (Bad Request)} if the competencesDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the competencesDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CompetencesDTO> updateCompetences(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody CompetencesDTO competencesDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Competences : {}, {}", id, competencesDTO);
        if (competencesDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, competencesDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!competencesRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        competencesDTO = competencesService.update(competencesDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, competencesDTO.getId().toString()))
            .body(competencesDTO);
    }

    /**
     * {@code PATCH  /competences/:id} : Partial updates given fields of an existing competences, field will ignore if it is null
     *
     * @param id the id of the competencesDTO to save.
     * @param competencesDTO the competencesDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated competencesDTO,
     * or with status {@code 400 (Bad Request)} if the competencesDTO is not valid,
     * or with status {@code 404 (Not Found)} if the competencesDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the competencesDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<CompetencesDTO> partialUpdateCompetences(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody CompetencesDTO competencesDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Competences partially : {}, {}", id, competencesDTO);
        if (competencesDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, competencesDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!competencesRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CompetencesDTO> result = competencesService.partialUpdate(competencesDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, competencesDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /competences} : get all the competences.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of competences in body.
     */
    @GetMapping("")
    public List<CompetencesDTO> getAllCompetences() {
        LOG.debug("REST request to get all Competences");
        return competencesService.findAll();
    }

    /**
     * {@code GET  /competences/:id} : get the "id" competences.
     *
     * @param id the id of the competencesDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the competencesDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CompetencesDTO> getCompetences(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Competences : {}", id);
        Optional<CompetencesDTO> competencesDTO = competencesService.findOne(id);
        return ResponseUtil.wrapOrNotFound(competencesDTO);
    }

    /**
     * {@code DELETE  /competences/:id} : delete the "id" competences.
     *
     * @param id the id of the competencesDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompetences(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Competences : {}", id);
        competencesService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
