package m2gdil.ugb.sat.web.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import m2gdil.ugb.sat.domain.Recruteur;
import m2gdil.ugb.sat.domain.UserProfile;
import m2gdil.ugb.sat.repository.RecruteurRepository;
import m2gdil.ugb.sat.repository.UserProfileRepository;
import m2gdil.ugb.sat.repository.UserRepository;
import m2gdil.ugb.sat.service.UserService;
import m2gdil.ugb.sat.service.dto.RegisterRecruteurDTO;
import m2gdil.ugb.sat.web.rest.vm.ManagedUserVM;


@RestController
@RequestMapping("/api")
public class RegisterRecruteurResource {
      private final UserService userService;
    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;
    private final RecruteurRepository recruteurRepository;

    public RegisterRecruteurResource(
        UserService userService,
        UserRepository userRepository,
        UserProfileRepository userProfileRepository,
        RecruteurRepository recruteurRepository
    ) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.userProfileRepository = userProfileRepository;
        this.recruteurRepository = recruteurRepository;
    }

    @PostMapping("/register-recruteur")
    public ResponseEntity<?> registerRecruteur(@RequestBody RegisterRecruteurDTO dto) {
        String login = dto.getEmail().split("@")[0]; // on dérive le login de l’email

        // Vérifier si login ou email existent
        if (userRepository.findOneByLogin(login.toLowerCase()).isPresent()) {
            return ResponseEntity.badRequest().body("Ce login est déjà utilisé.");
        }

        if (userRepository.findOneByEmailIgnoreCase(dto.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Cet email est déjà utilisé.");
        }

        // Créer User via JHipster
        ManagedUserVM userVM = new ManagedUserVM();
        userVM.setLogin(login);
        userVM.setEmail(dto.getEmail());
        userVM.setPassword(dto.getPassword());
        userVM.setLangKey("fr"); // ou "en"
        userVM.setFirstName("Recruteur");
        userVM.setLastName("Nouveau");

        m2gdil.ugb.sat.domain.User newUser = userService.registerUser(userVM, dto.getPassword());

        // Créer UserProfile
        UserProfile profile = new UserProfile();
        profile.setUser(newUser);
        userProfileRepository.save(profile);

        // Créer Recruteur vide lié au UserProfile
        Recruteur recruteur = new Recruteur();
        recruteur.setUser(profile);
        recruteurRepository.save(recruteur);

        return ResponseEntity.ok("Inscription réussie !");
    }
}
