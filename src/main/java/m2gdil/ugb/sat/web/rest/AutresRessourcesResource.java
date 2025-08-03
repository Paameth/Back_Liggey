package m2gdil.ugb.sat.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import m2gdil.ugb.sat.repository.AutresRessourcesRepository;
import m2gdil.ugb.sat.service.AutresRessourcesService;
import m2gdil.ugb.sat.service.dto.AutresRessourcesDTO;
import m2gdil.ugb.sat.web.rest.errors.BadRequestAlertException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link m2gdil.ugb.sat.domain.AutresRessources}.
 */
@RestController
@RequestMapping("/api/autres-ressources")
public class AutresRessourcesResource {

    private static final Logger LOG = LoggerFactory.getLogger(AutresRessourcesResource.class);

    private static final String ENTITY_NAME = "autresRessources";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AutresRessourcesService autresRessourcesService;

    private final AutresRessourcesRepository autresRessourcesRepository;

    public AutresRessourcesResource(
        AutresRessourcesService autresRessourcesService,
        AutresRessourcesRepository autresRessourcesRepository
    ) {
        this.autresRessourcesService = autresRessourcesService;
        this.autresRessourcesRepository = autresRessourcesRepository;
    }

    /**
     * {@code POST  /autres-ressources} : Create a new autresRessources.
     *
     * @param autresRessourcesDTO the autresRessourcesDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new autresRessourcesDTO, or with status {@code 400 (Bad Request)} if the autresRessources has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AutresRessourcesDTO> createAutresRessources(@RequestBody AutresRessourcesDTO autresRessourcesDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save AutresRessources : {}", autresRessourcesDTO);
        if (autresRessourcesDTO.getId() != null) {
            throw new BadRequestAlertException("A new autresRessources cannot already have an ID", ENTITY_NAME, "idexists");
        }
        autresRessourcesDTO = autresRessourcesService.save(autresRessourcesDTO);
        return ResponseEntity.created(new URI("/api/autres-ressources/" + autresRessourcesDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, autresRessourcesDTO.getId().toString()))
            .body(autresRessourcesDTO);
    }

    /**
     * {@code PUT  /autres-ressources/:id} : Updates an existing autresRessources.
     *
     * @param id the id of the autresRessourcesDTO to save.
     * @param autresRessourcesDTO the autresRessourcesDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated autresRessourcesDTO,
     * or with status {@code 400 (Bad Request)} if the autresRessourcesDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the autresRessourcesDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AutresRessourcesDTO> updateAutresRessources(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AutresRessourcesDTO autresRessourcesDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update AutresRessources : {}, {}", id, autresRessourcesDTO);
        if (autresRessourcesDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, autresRessourcesDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!autresRessourcesRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        autresRessourcesDTO = autresRessourcesService.update(autresRessourcesDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, autresRessourcesDTO.getId().toString()))
            .body(autresRessourcesDTO);
    }

    /**
     * {@code PATCH  /autres-ressources/:id} : Partial updates given fields of an existing autresRessources, field will ignore if it is null
     *
     * @param id the id of the autresRessourcesDTO to save.
     * @param autresRessourcesDTO the autresRessourcesDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated autresRessourcesDTO,
     * or with status {@code 400 (Bad Request)} if the autresRessourcesDTO is not valid,
     * or with status {@code 404 (Not Found)} if the autresRessourcesDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the autresRessourcesDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AutresRessourcesDTO> partialUpdateAutresRessources(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AutresRessourcesDTO autresRessourcesDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update AutresRessources partially : {}, {}", id, autresRessourcesDTO);
        if (autresRessourcesDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, autresRessourcesDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!autresRessourcesRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AutresRessourcesDTO> result = autresRessourcesService.partialUpdate(autresRessourcesDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, autresRessourcesDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /autres-ressources} : get all the autresRessources.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of autresRessources in body.
     */
    @GetMapping("")
    public List<AutresRessourcesDTO> getAllAutresRessources() {
        LOG.debug("REST request to get all AutresRessources");
        return autresRessourcesService.findAll();
    }

    /**
     * {@code GET  /autres-ressources/:id} : get the "id" autresRessources.
     *
     * @param id the id of the autresRessourcesDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the autresRessourcesDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AutresRessourcesDTO> getAutresRessources(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AutresRessources : {}", id);
        Optional<AutresRessourcesDTO> autresRessourcesDTO = autresRessourcesService.findOne(id);
        return ResponseUtil.wrapOrNotFound(autresRessourcesDTO);
    }

    /**
     * {@code DELETE  /autres-ressources/:id} : delete the "id" autresRessources.
     *
     * @param id the id of the autresRessourcesDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAutresRessources(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AutresRessources : {}", id);
        autresRessourcesService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
