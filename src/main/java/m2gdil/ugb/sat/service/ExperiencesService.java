package m2gdil.ugb.sat.service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import m2gdil.ugb.sat.domain.Experiences;
import m2gdil.ugb.sat.repository.ExperiencesRepository;
import m2gdil.ugb.sat.service.dto.ExperiencesDTO;
import m2gdil.ugb.sat.service.mapper.ExperiencesMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link m2gdil.ugb.sat.domain.Experiences}.
 */
@Service
@Transactional
public class ExperiencesService {

    private static final Logger LOG = LoggerFactory.getLogger(ExperiencesService.class);

    private final ExperiencesRepository experiencesRepository;

    private final ExperiencesMapper experiencesMapper;

    public ExperiencesService(ExperiencesRepository experiencesRepository, ExperiencesMapper experiencesMapper) {
        this.experiencesRepository = experiencesRepository;
        this.experiencesMapper = experiencesMapper;
    }

    /**
     * Save a experiences.
     *
     * @param experiencesDTO the entity to save.
     * @return the persisted entity.
     */
    public ExperiencesDTO save(ExperiencesDTO experiencesDTO) {
        LOG.debug("Request to save Experiences : {}", experiencesDTO);
        Experiences experiences = experiencesMapper.toEntity(experiencesDTO);
        experiences = experiencesRepository.save(experiences);
        return experiencesMapper.toDto(experiences);
    }

    /**
     * Update a experiences.
     *
     * @param experiencesDTO the entity to save.
     * @return the persisted entity.
     */
    public ExperiencesDTO update(ExperiencesDTO experiencesDTO) {
        LOG.debug("Request to update Experiences : {}", experiencesDTO);
        Experiences experiences = experiencesMapper.toEntity(experiencesDTO);
        experiences = experiencesRepository.save(experiences);
        return experiencesMapper.toDto(experiences);
    }

    /**
     * Partially update a experiences.
     *
     * @param experiencesDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ExperiencesDTO> partialUpdate(ExperiencesDTO experiencesDTO) {
        LOG.debug("Request to partially update Experiences : {}", experiencesDTO);

        return experiencesRepository
            .findById(experiencesDTO.getId())
            .map(existingExperiences -> {
                experiencesMapper.partialUpdate(existingExperiences, experiencesDTO);

                return existingExperiences;
            })
            .map(experiencesRepository::save)
            .map(experiencesMapper::toDto);
    }

    /**
     * Get all the experiences.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<ExperiencesDTO> findAll() {
        LOG.debug("Request to get all Experiences");
        return experiencesRepository.findAll().stream().map(experiencesMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one experiences by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ExperiencesDTO> findOne(Long id) {
        LOG.debug("Request to get Experiences : {}", id);
        return experiencesRepository.findById(id).map(experiencesMapper::toDto);
    }

    /**
     * Delete the experiences by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Experiences : {}", id);
        experiencesRepository.deleteById(id);
    }
}
