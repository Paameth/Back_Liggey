package m2gdil.ugb.sat.web.rest;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import m2gdil.ugb.sat.domain.Candidat;
import m2gdil.ugb.sat.domain.User;
import m2gdil.ugb.sat.domain.UserProfile;
import m2gdil.ugb.sat.domain.enumeration.TypeContrat;
import m2gdil.ugb.sat.repository.CandidatRepository;
import m2gdil.ugb.sat.repository.UserProfileRepository;
import m2gdil.ugb.sat.repository.UserRepository;
import m2gdil.ugb.sat.security.SecurityUtils;
import m2gdil.ugb.sat.service.CandidatService;
import m2gdil.ugb.sat.service.dto.CandidatDTO;
import m2gdil.ugb.sat.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link m2gdil.ugb.sat.domain.Candidat}.
 */
@RestController
@RequestMapping("/api/candidats")
public class CandidatResource {

    private static final Logger LOG = LoggerFactory.getLogger(CandidatResource.class);

    private static final String ENTITY_NAME = "candidat";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final CandidatService candidatService;

    private final CandidatRepository candidatRepository;

    private final UserRepository userRepository;

    private final UserProfileRepository userProfileRepository;

    private static final String CV_DIRECTORY = "uploads/cv/";


    public CandidatResource(CandidatService candidatService, CandidatRepository candidatRepository,UserRepository userRepository, UserProfileRepository userProfileRepository) {
        this.candidatService = candidatService;
        this.candidatRepository = candidatRepository;
        this.userRepository=userRepository;
        this.userProfileRepository=userProfileRepository;
    }

    /**
     * {@code POST  /candidats} : Create a new candidat.
     *
     * @param candidatDTO the candidatDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new candidatDTO, or with status {@code 400 (Bad Request)} if the candidat has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<CandidatDTO> createCandidat(@RequestBody CandidatDTO candidatDTO) throws URISyntaxException {
        LOG.debug("REST request to save Candidat : {}", candidatDTO);
        if (candidatDTO.getId() != null) {
            throw new BadRequestAlertException("A new candidat cannot already have an ID", ENTITY_NAME, "idexists");
        }
        candidatDTO = candidatService.save(candidatDTO);
        return ResponseEntity.created(new URI("/api/candidats/" + candidatDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, candidatDTO.getId().toString()))
            .body(candidatDTO);
    }

    /**
     * {@code PUT  /candidats/:id} : Updates an existing candidat.
     *
     * @param id the id of the candidatDTO to save.
     * @param candidatDTO the candidatDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated candidatDTO,
     * or with status {@code 400 (Bad Request)} if the candidatDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the candidatDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CandidatDTO> updateCandidat(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody CandidatDTO candidatDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Candidat : {}, {}", id, candidatDTO);
        if (candidatDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, candidatDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!candidatRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        candidatDTO = candidatService.update(candidatDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, candidatDTO.getId().toString()))
            .body(candidatDTO);
    }

    /**
     * {@code PATCH  /candidats/:id} : Partial updates given fields of an existing candidat, field will ignore if it is null
     *
     * @param id the id of the candidatDTO to save.
     * @param candidatDTO the candidatDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated candidatDTO,
     * or with status {@code 400 (Bad Request)} if the candidatDTO is not valid,
     * or with status {@code 404 (Not Found)} if the candidatDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the candidatDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<CandidatDTO> partialUpdateCandidat(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody CandidatDTO candidatDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Candidat partially : {}, {}", id, candidatDTO);
        if (candidatDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, candidatDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!candidatRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CandidatDTO> result = candidatService.partialUpdate(candidatDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, candidatDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /candidats} : get all the candidats.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of candidats in body.
     */
    @GetMapping("")
    public List<CandidatDTO> getAllCandidats() {
        LOG.debug("REST request to get all Candidats");
        return candidatService.findAll();
    }

    /**
     * {@code GET  /candidats/:id} : get the "id" candidat.
     *
     * @param id the id of the candidatDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the candidatDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CandidatDTO> getCandidat(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Candidat : {}", id);
        Optional<CandidatDTO> candidatDTO = candidatService.findOne(id);
        return ResponseUtil.wrapOrNotFound(candidatDTO);
    }

    /**
     * {@code DELETE  /candidats/:id} : delete the "id" candidat.
     *
     * @param id the id of the candidatDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidat(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Candidat : {}", id);
        candidatService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    @GetMapping("/is-candidat")
    public ResponseEntity<Boolean> isCandidat() {
        String login = SecurityUtils.getCurrentUserLogin().orElse(null);

        if (login == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(false);
        }

        boolean isCandidat = candidatRepository.findByUserLogin(login).isPresent();

        return ResponseEntity.ok(isCandidat);
    }

    //Completer profil

        @PostMapping("/complete-profile")
    @Transactional
    public ResponseEntity<?> completeProfile(
         @RequestParam("nom") String nom,
        @RequestParam("prenom") String prenom,
        @RequestParam("telephone") Integer telephone,
        @RequestParam("email") String email,
        @RequestParam("adresse") String adresse,
        @RequestParam("dateNaissance") String dateNaissanceStr
       
    ) {
        // Récupérer le login de l'utilisateur connecté via le token JWT
        String login = SecurityUtils.getCurrentUserLogin().orElseThrow(() ->
            new RuntimeException("Utilisateur non connecté")
        );

        // Récupérer le User
        m2gdil.ugb.sat.domain.User user = userRepository.findOneByLogin(login)
            .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // Récupérer le UserProfile lié
        UserProfile profile = userProfileRepository.findByUser(user)
            .orElseThrow(() -> new RuntimeException("UserProfile non trouvé"));

         // Mettre à jour les informations
        user.setFirstName(prenom);
        user.setLastName(nom);
        user.setEmail(email);
        profile.setTelephone(telephone);
        profile.setAdresse(adresse);


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate localDate = LocalDate.parse(dateNaissanceStr, formatter);
        Instant dateNaissance = localDate.atStartOfDay(ZoneId.systemDefault()).toInstant();

        profile.setDateNaissance(dateNaissance);

        

        userProfileRepository.save(profile);
        return ResponseEntity.ok(profile);
    }

     @GetMapping("/candidat")
    public ResponseEntity<?> getCurrentCandidat() {
        String login = SecurityUtils.getCurrentUserLogin()
            .orElseThrow(() -> new RuntimeException("Utilisateur non connecté"));

        
        //recuperer le user
        m2gdil.ugb.sat.domain.User user = userRepository.findOneByLogin(login)
            .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));


        // Récupérer le UserProfile lié    
        var profile = userProfileRepository.findByUser(user)
            .orElseThrow(() -> new RuntimeException("Profil non trouvé"));

        

        Map<String, Object> response = new HashMap<>();
        response.put("nom", user.getLastName());
        response.put("prenom", user.getFirstName());
        response.put("telephone", profile.getTelephone());
        response.put("email", user.getEmail());
        response.put("adresse", profile.getAdresse());
        response.put("dateNaissance", profile.getDateNaissance());
        
        return ResponseEntity.ok(response);
    }


    @PostMapping("/ajouter-travail-recherche")
@Transactional
public ResponseEntity<?> ajouterTravailRecherche(
    @RequestParam("intitule") String intitule,
    @RequestParam("ville") String ville,
    @RequestParam("contrat") TypeContrat contrat,
    @RequestParam("salaire") Integer salaire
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

    // 5️⃣ Mettre à jour les infos
    candidat.setIntitulePoste(intitule);
    candidat.setSalaireDesiree(salaire);
    candidat.setTypeContratRecherche(contrat);
    candidat.setVille(ville);

    candidatRepository.save(candidat);

    return ResponseEntity.ok(candidat);
}


//api pour televerser le cv

@PostMapping("/upload-cv")
@Transactional
public ResponseEntity<?> uploadCv(@RequestParam("cv") MultipartFile cvFile) throws IOException {
    String login = SecurityUtils.getCurrentUserLogin()
        .orElseThrow(() -> new RuntimeException("Utilisateur non connecté"));

    User user = userRepository.findOneByLogin(login)
        .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

    UserProfile profile = userProfileRepository.findByUser(user)
        .orElseThrow(() -> new RuntimeException("Profil non trouvé"));

    Candidat candidat = candidatRepository.findByUser(profile)
        .orElseThrow(() -> new RuntimeException("Candidat non trouvé"));

    // 📁 Enregistrer le fichier dans un répertoire local
    Path uploadDir = Paths.get("uploads/cv");
    Files.createDirectories(uploadDir);

    String fileName = UUID.randomUUID() + "_" + cvFile.getOriginalFilename();
    Path filePath = uploadDir.resolve(fileName);
    Files.copy(cvFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

    // 🗃️ Enregistrer le chemin du fichier dans la base
    candidat.setCv(filePath.toString());
    candidatRepository.save(candidat);

    return ResponseEntity.ok(Map.of("message", "CV uploadé avec succès !"));
}



}
