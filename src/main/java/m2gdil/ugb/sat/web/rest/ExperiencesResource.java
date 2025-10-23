package m2gdil.ugb.sat.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import m2gdil.ugb.sat.domain.Candidat;
import m2gdil.ugb.sat.domain.UserProfile;
import m2gdil.ugb.sat.domain.enumeration.TypeContrat;
import m2gdil.ugb.sat.repository.CandidatRepository;
import m2gdil.ugb.sat.repository.ExperiencesRepository;
import m2gdil.ugb.sat.repository.UserProfileRepository;
import m2gdil.ugb.sat.repository.UserRepository;
import m2gdil.ugb.sat.security.SecurityUtils;
import m2gdil.ugb.sat.service.CandidatService;
import m2gdil.ugb.sat.service.ExperiencesService;
import m2gdil.ugb.sat.service.dto.ExperiencesDTO;
import m2gdil.ugb.sat.web.rest.errors.BadRequestAlertException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import m2gdil.ugb.sat.domain.Experiences;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link m2gdil.ugb.sat.domain.Experiences}.
 */
@RestController
@RequestMapping("/api/experiences")
public class ExperiencesResource {

    private static final Logger LOG = LoggerFactory.getLogger(ExperiencesResource.class);

    private static final String ENTITY_NAME = "experiences";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ExperiencesService experiencesService;

    private final ExperiencesRepository experiencesRepository;
    private final CandidatService candidatService;

    private final CandidatRepository candidatRepository;

    private final UserRepository userRepository;

    private final UserProfileRepository userProfileRepository;

    

    public ExperiencesResource(ExperiencesService experiencesService, ExperiencesRepository experiencesRepository,CandidatService candidatService, CandidatRepository candidatRepository, UserRepository userRepository, UserProfileRepository userProfileRepository) {
        this.experiencesService = experiencesService;
        this.experiencesRepository = experiencesRepository;
        this.candidatService = candidatService;
        this.candidatRepository = candidatRepository;
        this.userRepository=userRepository;
        this.userProfileRepository=userProfileRepository;
    }

    /**
     * {@code POST  /experiences} : Create a new experiences.
     *
     * @param experiencesDTO the experiencesDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new experiencesDTO, or with status {@code 400 (Bad Request)} if the experiences has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ExperiencesDTO> createExperiences(@Valid @RequestBody ExperiencesDTO experiencesDTO) throws URISyntaxException {
        LOG.debug("REST request to save Experiences : {}", experiencesDTO);
        if (experiencesDTO.getId() != null) {
            throw new BadRequestAlertException("A new experiences cannot already have an ID", ENTITY_NAME, "idexists");
        }
        experiencesDTO = experiencesService.save(experiencesDTO);
        return ResponseEntity.created(new URI("/api/experiences/" + experiencesDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, experiencesDTO.getId().toString()))
            .body(experiencesDTO);
    }

    /**
     * {@code PUT  /experiences/:id} : Updates an existing experiences.
     *
     * @param id the id of the experiencesDTO to save.
     * @param experiencesDTO the experiencesDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated experiencesDTO,
     * or with status {@code 400 (Bad Request)} if the experiencesDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the experiencesDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ExperiencesDTO> updateExperiences(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ExperiencesDTO experiencesDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Experiences : {}, {}", id, experiencesDTO);
        if (experiencesDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, experiencesDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!experiencesRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        experiencesDTO = experiencesService.update(experiencesDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, experiencesDTO.getId().toString()))
            .body(experiencesDTO);
    }

    /**
     * {@code PATCH  /experiences/:id} : Partial updates given fields of an existing experiences, field will ignore if it is null
     *
     * @param id the id of the experiencesDTO to save.
     * @param experiencesDTO the experiencesDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated experiencesDTO,
     * or with status {@code 400 (Bad Request)} if the experiencesDTO is not valid,
     * or with status {@code 404 (Not Found)} if the experiencesDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the experiencesDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ExperiencesDTO> partialUpdateExperiences(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ExperiencesDTO experiencesDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Experiences partially : {}, {}", id, experiencesDTO);
        if (experiencesDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, experiencesDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!experiencesRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ExperiencesDTO> result = experiencesService.partialUpdate(experiencesDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, experiencesDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /experiences} : get all the experiences.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of experiences in body.
     */
    @GetMapping("")
    public List<ExperiencesDTO> getAllExperiences() {
        LOG.debug("REST request to get all Experiences");
        return experiencesService.findAll();
    }

    /**
     * {@code GET  /experiences/:id} : get the "id" experiences.
     *
     * @param id the id of the experiencesDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the experiencesDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ExperiencesDTO> getExperiences(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Experiences : {}", id);
        Optional<ExperiencesDTO> experiencesDTO = experiencesService.findOne(id);
        return ResponseUtil.wrapOrNotFound(experiencesDTO);
    }

    /**
     * {@code DELETE  /experiences/:id} : delete the "id" experiences.
     *
     * @param id the id of the experiencesDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExperiences(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Experiences : {}", id);
        experiencesService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }


    @PostMapping("/ajouter-experience")
@Transactional
public ResponseEntity<?> ajouterExperience(
    @RequestParam("poste") String poste,
    @RequestParam("ville") String ville,
    @RequestParam("contrat") TypeContrat contrat,
    @RequestParam("entreprise") String entreprise
) {
    // 1️⃣ Récupérer le login de l'utilisateur connecté
    String login = SecurityUtils.getCurrentUserLogin().orElseThrow(() ->
        new RuntimeException("Utilisateur non connecté")
    );

    // 2️⃣ Récupérer le User
    m2gdil.ugb.sat.domain.User user = userRepository.findOneByLogin(login)
        .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

    // 3️⃣ Récupérer le UserProfile
    UserProfile profile = userProfileRepository.findByUser(user)
        .orElseThrow(() -> new RuntimeException("Profil non trouvé"));

    // 4️⃣ Récupérer le Candidat lié à ce UserProfile
    Candidat candidat = candidatRepository.findByUser(profile)
        .orElseThrow(() -> new RuntimeException("Candidat non trouvé"));
    
    Experiences experience = experiencesRepository.findByUser(candidat)
        .orElseThrow(() -> new RuntimeException("Experience non trouvé"));

    // 5️⃣ Mettre à jour les infos
    experience.setPoste(poste);
    experience.setTypeContrat(contrat);
    experience.setEntreprise(entreprise);
    experience.setVille(ville);

   experiencesRepository.save(experience);

    return ResponseEntity.ok(candidat);
}
}
