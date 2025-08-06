package m2gdil.ugb.sat.service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import m2gdil.ugb.sat.domain.Offre;
import m2gdil.ugb.sat.domain.enumeration.TypeContrat;
import m2gdil.ugb.sat.repository.OffreRepository;
import m2gdil.ugb.sat.service.dto.OffreDTO;
import m2gdil.ugb.sat.service.mapper.OffreMapper;

/**
 * Service Implementation for managing {@link m2gdil.ugb.sat.domain.Offre}.
 */
@Service
@Transactional
public class OffreService {

    private static final Logger LOG = LoggerFactory.getLogger(OffreService.class);

    private final OffreRepository offreRepository;

    private final OffreMapper offreMapper;

    public OffreService(OffreRepository offreRepository, OffreMapper offreMapper) {
        this.offreRepository = offreRepository;
        this.offreMapper = offreMapper;
    }

    /**
     * Save a offre.
     *
     * @param offreDTO the entity to save.
     * @return the persisted entity.
     */
    public OffreDTO save(OffreDTO offreDTO) {
        LOG.debug("Request to save Offre : {}", offreDTO);
        Offre offre = offreMapper.toEntity(offreDTO);
        offre = offreRepository.save(offre);
        return offreMapper.toDto(offre);
    }

    /**
     * Update a offre.
     *
     * @param offreDTO the entity to save.
     * @return the persisted entity.
     */
    public OffreDTO update(OffreDTO offreDTO) {
        LOG.debug("Request to update Offre : {}", offreDTO);
        Offre offre = offreMapper.toEntity(offreDTO);
        offre = offreRepository.save(offre);
        return offreMapper.toDto(offre);
    }

    /**
     * Partially update a offre.
     *
     * @param offreDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<OffreDTO> partialUpdate(OffreDTO offreDTO) {
        LOG.debug("Request to partially update Offre : {}", offreDTO);

        return offreRepository
            .findById(offreDTO.getId())
            .map(existingOffre -> {
                offreMapper.partialUpdate(existingOffre, offreDTO);

                return existingOffre;
            })
            .map(offreRepository::save)
            .map(offreMapper::toDto);
    }

    /**
     * Get all the offres.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<OffreDTO> findAll() {
        LOG.debug("Request to get all Offres");
        return offreRepository.findAll().stream().map(offreMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one offre by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<OffreDTO> findOne(Long id) {
        LOG.debug("Request to get Offre : {}", id);
        return offreRepository.findById(id).map(offreMapper::toDto);
    }

    /**
     * Delete the offre by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Offre : {}", id);
        offreRepository.deleteById(id);
    }


    //ajout de la methode de recherche par type de contrat,localisation etc
    public List<OffreDTO> searchOffres(TypeContrat typeContrat, String localisation, String poste) {
    if (localisation != null && localisation.trim().isEmpty()) {
        localisation = null;
    }
    if (poste != null && poste.trim().isEmpty()) {
        poste = null;
    }

    List<Offre> offres = offreRepository.searchOffres(typeContrat, localisation, poste);
    return offres.stream().map(offreMapper::toDto).collect(Collectors.toList());
}


}
