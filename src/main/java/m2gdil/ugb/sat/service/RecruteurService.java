package m2gdil.ugb.sat.service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import m2gdil.ugb.sat.domain.Recruteur;
import m2gdil.ugb.sat.repository.RecruteurRepository;
import m2gdil.ugb.sat.repository.UserProfileRepository;
import m2gdil.ugb.sat.repository.UserRepository;
import m2gdil.ugb.sat.security.SecurityUtils;
import m2gdil.ugb.sat.service.dto.RecruteurDTO;
import m2gdil.ugb.sat.service.mapper.RecruteurMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link m2gdil.ugb.sat.domain.Recruteur}.
 */
@Service
@Transactional
public class RecruteurService {

    private static final Logger LOG = LoggerFactory.getLogger(RecruteurService.class);

    private final RecruteurRepository recruteurRepository;

    private final RecruteurMapper recruteurMapper;


    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;

    public RecruteurService(RecruteurRepository recruteurRepository, RecruteurMapper recruteurMapper,UserRepository userRepository,
                            UserProfileRepository userProfileRepository) {
        this.userRepository = userRepository;
        this.userProfileRepository = userProfileRepository;
        this.recruteurRepository = recruteurRepository;
        this.recruteurMapper = recruteurMapper;
    }

    /**
     * Save a recruteur.
     *
     * @param recruteurDTO the entity to save.
     * @return the persisted entity.
     */
    public RecruteurDTO save(RecruteurDTO recruteurDTO) {
        LOG.debug("Request to save Recruteur : {}", recruteurDTO);
        Recruteur recruteur = recruteurMapper.toEntity(recruteurDTO);
        recruteur = recruteurRepository.save(recruteur);
        return recruteurMapper.toDto(recruteur);
    }

    /**
     * Update a recruteur.
     *
     * @param recruteurDTO the entity to save.
     * @return the persisted entity.
     */
    public RecruteurDTO update(RecruteurDTO recruteurDTO) {
        LOG.debug("Request to update Recruteur : {}", recruteurDTO);
        Recruteur recruteur = recruteurMapper.toEntity(recruteurDTO);
        recruteur = recruteurRepository.save(recruteur);
        return recruteurMapper.toDto(recruteur);
    }

    /**
     * Partially update a recruteur.
     *
     * @param recruteurDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<RecruteurDTO> partialUpdate(RecruteurDTO recruteurDTO) {
        LOG.debug("Request to partially update Recruteur : {}", recruteurDTO);

        return recruteurRepository
            .findById(recruteurDTO.getId())
            .map(existingRecruteur -> {
                recruteurMapper.partialUpdate(existingRecruteur, recruteurDTO);

                return existingRecruteur;
            })
            .map(recruteurRepository::save)
            .map(recruteurMapper::toDto);
    }

    /**
     * Get all the recruteurs.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<RecruteurDTO> findAll() {
        LOG.debug("Request to get all Recruteurs");
        return recruteurRepository.findAll().stream().map(recruteurMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one recruteur by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<RecruteurDTO> findOne(Long id) {
        LOG.debug("Request to get Recruteur : {}", id);
        return recruteurRepository.findById(id).map(recruteurMapper::toDto);
    }

    /**
     * Delete the recruteur by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Recruteur : {}", id);
        recruteurRepository.deleteById(id);
    }

    public Optional<Long> getRecruteurIdForCurrentUser() {
        return SecurityUtils.getCurrentUserLogin() // Optional<String> login
            .flatMap(login -> userRepository.findOneByLogin(login)) // Optional<User>
            .flatMap(user -> {
                Long jhiUserId = user.getId(); // jhi_user.id
                return userProfileRepository.findOneByUserId(jhiUserId); // Optional<UserProfile>
            })
            .flatMap(userProfile -> {
                Long userProfileId = userProfile.getId(); // user_profile.id
                return recruteurRepository.findOneByUserId(userProfileId); // Optional<Recruteur>
            })
            .map(Recruteur::getId); // Optional<Long>
    }
}
