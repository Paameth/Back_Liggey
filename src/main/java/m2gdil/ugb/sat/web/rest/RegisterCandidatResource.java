package m2gdil.ugb.sat.web.rest;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.transaction.Transactional;
import m2gdil.ugb.sat.domain.Candidat;
import m2gdil.ugb.sat.domain.UserProfile;
import m2gdil.ugb.sat.repository.CandidatRepository;
import m2gdil.ugb.sat.repository.UserProfileRepository;
import m2gdil.ugb.sat.repository.UserRepository;
import m2gdil.ugb.sat.service.UserService;
import m2gdil.ugb.sat.service.dto.RegisterCandidatDTO;
import m2gdil.ugb.sat.web.rest.vm.ManagedUserVM;



@RestController
@RequestMapping("/api")
public class RegisterCandidatResource {

    private final UserService userService;
    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;
    private final CandidatRepository candidatRepository;

    public RegisterCandidatResource(
        UserService userService,
        UserRepository userRepository,
        UserProfileRepository userProfileRepository,
        CandidatRepository candidatRepository
    ) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.userProfileRepository = userProfileRepository;
        this.candidatRepository = candidatRepository;
    }

    @PostMapping("/register-candidat")
    @Transactional // ← ajoute ça ici
    public ResponseEntity<?> registerCandidat(@RequestBody RegisterCandidatDTO dto) {
        String login = dto.getLogin();

        if (login == null || login.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Le login est obligatoire.");
        }

        // Vérifier si login existe déjà
        if (userRepository.findOneByLogin(login.toLowerCase()).isPresent()) {
            return ResponseEntity.badRequest().body("Ce login est déjà utilisé.");
        }

        // Créer User via JHipster
        ManagedUserVM userVM = new ManagedUserVM();
        userVM.setLogin(login);
        userVM.setPassword(dto.getPassword());
        userVM.setLangKey("fr");
        userVM.setFirstName("");
        userVM.setLastName("");

        m2gdil.ugb.sat.domain.User newUser = userService.registerUser(userVM, dto.getPassword());

        // Créer UserProfile
        UserProfile profile = new UserProfile();
        profile.setUser(newUser);
        userProfileRepository.save(profile);

        // Créer Candidat vide lié au UserProfile
        Candidat candidat = new Candidat();
        candidat.setUser(profile);
        candidatRepository.save(candidat);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Inscription réussie !");
        return ResponseEntity.ok(response);


    }
}
