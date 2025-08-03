package m2gdil.ugb.sat.service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import m2gdil.ugb.sat.domain.Competences;
import m2gdil.ugb.sat.repository.CompetencesRepository;
import m2gdil.ugb.sat.service.dto.CompetencesDTO;
import m2gdil.ugb.sat.service.mapper.CompetencesMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link m2gdil.ugb.sat.domain.Competences}.
 */
@Service
@Transactional
public class CompetencesService {

    private static final Logger LOG = LoggerFactory.getLogger(CompetencesService.class);

    private final CompetencesRepository competencesRepository;

    private final CompetencesMapper competencesMapper;

    public CompetencesService(CompetencesRepository competencesRepository, CompetencesMapper competencesMapper) {
        this.competencesRepository = competencesRepository;
        this.competencesMapper = competencesMapper;
    }

    /**
     * Save a competences.
     *
     * @param competencesDTO the entity to save.
     * @return the persisted entity.
     */
    public CompetencesDTO save(CompetencesDTO competencesDTO) {
        LOG.debug("Request to save Competences : {}", competencesDTO);
        Competences competences = competencesMapper.toEntity(competencesDTO);
        competences = competencesRepository.save(competences);
        return competencesMapper.toDto(competences);
    }

    /**
     * Update a competences.
     *
     * @param competencesDTO the entity to save.
     * @return the persisted entity.
     */
    public CompetencesDTO update(CompetencesDTO competencesDTO) {
        LOG.debug("Request to update Competences : {}", competencesDTO);
        Competences competences = competencesMapper.toEntity(competencesDTO);
        competences = competencesRepository.save(competences);
        return competencesMapper.toDto(competences);
    }

    /**
     * Partially update a competences.
     *
     * @param competencesDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<CompetencesDTO> partialUpdate(CompetencesDTO competencesDTO) {
        LOG.debug("Request to partially update Competences : {}", competencesDTO);

        return competencesRepository
            .findById(competencesDTO.getId())
            .map(existingCompetences -> {
                competencesMapper.partialUpdate(existingCompetences, competencesDTO);

                return existingCompetences;
            })
            .map(competencesRepository::save)
            .map(competencesMapper::toDto);
    }

    /**
     * Get all the competences.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<CompetencesDTO> findAll() {
        LOG.debug("Request to get all Competences");
        return competencesRepository.findAll().stream().map(competencesMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one competences by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<CompetencesDTO> findOne(Long id) {
        LOG.debug("Request to get Competences : {}", id);
        return competencesRepository.findById(id).map(competencesMapper::toDto);
    }

    /**
     * Delete the competences by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Competences : {}", id);
        competencesRepository.deleteById(id);
    }
}
