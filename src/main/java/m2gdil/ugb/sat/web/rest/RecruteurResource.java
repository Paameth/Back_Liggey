package m2gdil.ugb.sat.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import m2gdil.ugb.sat.domain.UserProfile;
import m2gdil.ugb.sat.repository.CandidatRepository;

import m2gdil.ugb.sat.domain.Recruteur;
import m2gdil.ugb.sat.repository.RecruteurRepository;
import m2gdil.ugb.sat.repository.UserProfileRepository;
import m2gdil.ugb.sat.repository.UserRepository;
import m2gdil.ugb.sat.security.SecurityUtils;
import m2gdil.ugb.sat.service.CandidatService;
import m2gdil.ugb.sat.service.RecruteurService;
import m2gdil.ugb.sat.service.dto.RecruteurDTO;
import m2gdil.ugb.sat.web.rest.errors.BadRequestAlertException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;
import java.util.Map;
import java.util.HashMap;

/**
 * REST controller for managing {@link m2gdil.ugb.sat.domain.Recruteur}.
 */
@RestController
@RequestMapping("/api/recruteurs")
public class RecruteurResource {

    private static final Logger LOG = LoggerFactory.getLogger(RecruteurResource.class);

    private static final String ENTITY_NAME = "recruteur";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final RecruteurService recruteurService;

    private final RecruteurRepository recruteurRepository;

    private final UserRepository userRepository;

    private final UserProfileRepository userProfileRepository;

    


    

    public RecruteurResource(RecruteurService recruteurService, RecruteurRepository recruteurRepository,UserRepository userRepository, UserProfileRepository userProfileRepository) {
        this.recruteurService = recruteurService;
        this.recruteurRepository = recruteurRepository;
        this.userRepository=userRepository;
        this.userProfileRepository=userProfileRepository;
    }

    /**
     * {@code POST  /recruteurs} : Create a new recruteur.
     *
     * @param recruteurDTO the recruteurDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new recruteurDTO, or with status {@code 400 (Bad Request)} if the recruteur has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<RecruteurDTO> createRecruteur(@Valid @RequestBody RecruteurDTO recruteurDTO) throws URISyntaxException {
        LOG.debug("REST request to save Recruteur : {}", recruteurDTO);
        if (recruteurDTO.getId() != null) {
            throw new BadRequestAlertException("A new recruteur cannot already have an ID", ENTITY_NAME, "idexists");
        }
        recruteurDTO = recruteurService.save(recruteurDTO);
        return ResponseEntity.created(new URI("/api/recruteurs/" + recruteurDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, recruteurDTO.getId().toString()))
            .body(recruteurDTO);
    }

    /**
     * {@code PUT  /recruteurs/:id} : Updates an existing recruteur.
     *
     * @param id the id of the recruteurDTO to save.
     * @param recruteurDTO the recruteurDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated recruteurDTO,
     * or with status {@code 400 (Bad Request)} if the recruteurDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the recruteurDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RecruteurDTO> updateRecruteur(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RecruteurDTO recruteurDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Recruteur : {}, {}", id, recruteurDTO);
        if (recruteurDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, recruteurDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!recruteurRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        recruteurDTO = recruteurService.update(recruteurDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, recruteurDTO.getId().toString()))
            .body(recruteurDTO);
    }

    /**
     * {@code PATCH  /recruteurs/:id} : Partial updates given fields of an existing recruteur, field will ignore if it is null
     *
     * @param id the id of the recruteurDTO to save.
     * @param recruteurDTO the recruteurDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated recruteurDTO,
     * or with status {@code 400 (Bad Request)} if the recruteurDTO is not valid,
     * or with status {@code 404 (Not Found)} if the recruteurDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the recruteurDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RecruteurDTO> partialUpdateRecruteur(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RecruteurDTO recruteurDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Recruteur partially : {}, {}", id, recruteurDTO);
        if (recruteurDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, recruteurDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!recruteurRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RecruteurDTO> result = recruteurService.partialUpdate(recruteurDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, recruteurDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /recruteurs} : get all the recruteurs.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of recruteurs in body.
     */
    @GetMapping("")
    public List<RecruteurDTO> getAllRecruteurs() {
        LOG.debug("REST request to get all Recruteurs");
        return recruteurService.findAll();
    }

    /**
     * {@code GET  /recruteurs/:id} : get the "id" recruteur.
     *
     * @param id the id of the recruteurDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the recruteurDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RecruteurDTO> getRecruteur(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Recruteur : {}", id);
        Optional<RecruteurDTO> recruteurDTO = recruteurService.findOne(id);
        return ResponseUtil.wrapOrNotFound(recruteurDTO);
    }

    /**
     * {@code DELETE  /recruteurs/:id} : delete the "id" recruteur.
     *
     * @param id the id of the recruteurDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecruteur(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Recruteur : {}", id);
        recruteurService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

   @GetMapping("/is-recruteur")
public ResponseEntity<Boolean> isRecruteur() {
    String login = SecurityUtils.getCurrentUserLogin().orElse(null);

    if (login == null) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(false);
    }

    boolean isRecruteur = recruteurRepository.findByUserLogin(login).isPresent();

    return ResponseEntity.ok(isRecruteur);
}

//Recuperer le recruteur connecte

 @GetMapping("/recruteur")
    public ResponseEntity<?> getCurrentRecruteur() {
        String login = SecurityUtils.getCurrentUserLogin()
            .orElseThrow(() -> new RuntimeException("Utilisateur non connecté"));

        
        //recuperer le user
        m2gdil.ugb.sat.domain.User user = userRepository.findOneByLogin(login)
            .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));


        // Récupérer le UserProfile lié    
        var profile = userProfileRepository.findByUser(user)
            .orElseThrow(() -> new RuntimeException("Profil non trouvé"));

        var recruteur=recruteurRepository.findByUser(profile)
            .orElseThrow(() -> new RuntimeException("Recruteur non trouvé"));
        
        Map<String, Object> response = new HashMap<>();
        response.put("nom_entreprise",recruteur.getNomEntreprise());
        response.put("secteur_entreprise", recruteur.getSecteurEntreprise());
        response.put("firstname", user.getFirstName());
        response.put("lastname", user.getLastName());
        response.put("email", user.getEmail());
       
       
        return ResponseEntity.ok(response);
    }


//Completer profil recruteur

  @PostMapping("/complete-profile")
    @Transactional
    public ResponseEntity<?> completeProfile(
         @RequestParam("nom_entreprise") String nom_entreprise,
        @RequestParam("secteur_entreprise") String secteur_entreprise,
        @RequestParam("firstname") String firstname,
         @RequestParam("lastname") String lastname,
        @RequestParam("email") String email
       
      
       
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
        
        var recruteur=recruteurRepository.findByUser(profile)
            .orElseThrow(() -> new RuntimeException("Recruteur non trouvé"));

         // Mettre à jour les informations
        recruteur.setNomEntreprise(nom_entreprise);
        recruteur.setSecteurEntreprise(secteur_entreprise);
        user.setEmail(email);
        user.setFirstName(firstname);
        user.setLastName(lastname);


        

        

        userRepository.save(user);
        recruteurRepository.save(recruteur);
        return ResponseEntity.ok(profile);
    }

@GetMapping("/me")
public ResponseEntity<?> getRecruteurConnecte() {
    // Récupérer le login de l'utilisateur connecté
    String login = SecurityUtils.getCurrentUserLogin()
            .orElseThrow(() -> new RuntimeException("Utilisateur non connecté"));

    // Chercher le recruteur par login
    Recruteur recruteur = recruteurRepository.findByUserLogin(login)
            .orElseThrow(() -> new RuntimeException("Recruteur non trouvé"));

    // Construire la réponse avec l'ID et autres infos
    Map<String, Object> response = new HashMap<>();
    response.put("id", recruteur.getId()); // 🔹 l'ID réel

   

    return ResponseEntity.ok(response);
}


}
