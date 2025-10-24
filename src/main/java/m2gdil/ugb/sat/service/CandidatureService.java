package m2gdil.ugb.sat.service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import m2gdil.ugb.sat.domain.Candidature;
import m2gdil.ugb.sat.repository.CandidatureRepository;
import m2gdil.ugb.sat.service.dto.CandidatureDTO;
import m2gdil.ugb.sat.service.mapper.CandidatureMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import m2gdil.ugb.sat.domain.Candidat;
import m2gdil.ugb.sat.domain.Offre;
import m2gdil.ugb.sat.domain.User;
import m2gdil.ugb.sat.domain.UserProfile;
import m2gdil.ugb.sat.repository.CandidatRepository;
import m2gdil.ugb.sat.repository.OffreRepository;
import m2gdil.ugb.sat.repository.UserRepository;
import m2gdil.ugb.sat.repository.UserProfileRepository;
import m2gdil.ugb.sat.security.SecurityUtils;
import java.time.Instant;
import java.util.Optional;


/**
 * Service Implementation for managing {@link m2gdil.ugb.sat.domain.Candidature}.
 */
@Service
@Transactional
public class CandidatureService {

    private static final Logger LOG = LoggerFactory.getLogger(CandidatureService.class);

    private final CandidatureRepository candidatureRepository;

    private final CandidatureMapper candidatureMapper;


    private final UserRepository userRepository;
private final UserProfileRepository userProfileRepository;
private final CandidatRepository candidatRepository;
private final OffreRepository offreRepository;


    public CandidatureService(
    CandidatureRepository candidatureRepository,
    CandidatureMapper candidatureMapper,
    UserRepository userRepository,
    UserProfileRepository userProfileRepository,
    CandidatRepository candidatRepository,
    OffreRepository offreRepository
) {
    this.candidatureRepository = candidatureRepository;
    this.candidatureMapper = candidatureMapper;
    this.userRepository = userRepository;
    this.userProfileRepository = userProfileRepository;
    this.candidatRepository = candidatRepository;
    this.offreRepository = offreRepository;
}


    /**
     * Save a candidature.
     *
     * @param candidatureDTO the entity to save.
     * @return the persisted entity.
     */
    public CandidatureDTO save(CandidatureDTO candidatureDTO) {
        LOG.debug("Request to save Candidature : {}", candidatureDTO);
        Candidature candidature = candidatureMapper.toEntity(candidatureDTO);
        candidature = candidatureRepository.save(candidature);
        return candidatureMapper.toDto(candidature);
    }

    /**
     * Update a candidature.
     *
     * @param candidatureDTO the entity to save.
     * @return the persisted entity.
     */
    public CandidatureDTO update(CandidatureDTO candidatureDTO) {
        LOG.debug("Request to update Candidature : {}", candidatureDTO);
        Candidature candidature = candidatureMapper.toEntity(candidatureDTO);
        candidature = candidatureRepository.save(candidature);
        return candidatureMapper.toDto(candidature);
    }

    /**
     * Partially update a candidature.
     *
     * @param candidatureDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<CandidatureDTO> partialUpdate(CandidatureDTO candidatureDTO) {
        LOG.debug("Request to partially update Candidature : {}", candidatureDTO);

        return candidatureRepository
            .findById(candidatureDTO.getId())
            .map(existingCandidature -> {
                candidatureMapper.partialUpdate(existingCandidature, candidatureDTO);

                return existingCandidature;
            })
            .map(candidatureRepository::save)
            .map(candidatureMapper::toDto);
    }

    /**
     * Get all the candidatures.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<CandidatureDTO> findAll() {
        LOG.debug("Request to get all Candidatures");
        return candidatureRepository.findAll().stream().map(candidatureMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one candidature by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<CandidatureDTO> findOne(Long id) {
        LOG.debug("Request to get Candidature : {}", id);
        return candidatureRepository.findById(id).map(candidatureMapper::toDto);
    }

    /**
     * Delete the candidature by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Candidature : {}", id);
        candidatureRepository.deleteById(id);
    }


/**
 * Retourne l'id du candidat associé à l'utilisateur actuellement connecté.
 * Chaîne : jhi_user.id -> user_profile.user_id -> candidat.user_id
 */
public Optional<Long> getCandidatIdForCurrentUser() {
    return SecurityUtils.getCurrentUserLogin() // Optional<String> login
        .flatMap(login -> userRepository.findOneByLogin(login)) // Optional<User>
        .flatMap(user -> {
            Long jhiUserId = user.getId(); // jhi_user.id
            return userProfileRepository.findOneByUserId(jhiUserId); // Optional<UserProfile>
        })
        .flatMap(userProfile -> {
            Long userProfileId = userProfile.getId(); // user_profile.id
            return candidatRepository.findOneByUserId(userProfileId); // Optional<Candidat>
        })
        .map(Candidat::getId); // Optional<Long>
}



/**
 * Enregistre une candidature pour l'utilisateur connecté.
 */
public CandidatureDTO postuler(Long offreId) {
    Long candidatId = getCandidatIdForCurrentUser()
        .orElseThrow(() -> new RuntimeException("Utilisateur non connecté ou non candidat"));

    Candidat candidat = candidatRepository.findById(candidatId)
        .orElseThrow(() -> new RuntimeException("Candidat introuvable"));

    Offre offre = offreRepository.findById(offreId)
        .orElseThrow(() -> new RuntimeException("Offre introuvable"));

    Candidature candidature = new Candidature();
    candidature.setDateCandidature(Instant.now());
    candidature.setCandidat(candidat);
    candidature.setOffre(offre);

    candidature = candidatureRepository.save(candidature);
    return candidatureMapper.toDto(candidature);
}

    
}
