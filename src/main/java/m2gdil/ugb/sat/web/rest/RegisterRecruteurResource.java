package m2gdil.ugb.sat.web.rest;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.transaction.Transactional;

import org.springframework.web.bind.annotation.RequestBody;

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
    @Transactional // ← ajoute ça ici
    public ResponseEntity<?> registerRecruteur(@RequestBody RegisterRecruteurDTO dto) {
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

        // Créer Recruteur vide lié au UserProfile
        Recruteur recruteur = new Recruteur();
        recruteur.setUser(profile);
        recruteurRepository.save(recruteur);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Inscription réussie !");
        return ResponseEntity.ok(response);


    }

}
