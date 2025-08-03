package m2gdil.ugb.sat.service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import m2gdil.ugb.sat.domain.AutresRessources;
import m2gdil.ugb.sat.repository.AutresRessourcesRepository;
import m2gdil.ugb.sat.service.dto.AutresRessourcesDTO;
import m2gdil.ugb.sat.service.mapper.AutresRessourcesMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link m2gdil.ugb.sat.domain.AutresRessources}.
 */
@Service
@Transactional
public class AutresRessourcesService {

    private static final Logger LOG = LoggerFactory.getLogger(AutresRessourcesService.class);

    private final AutresRessourcesRepository autresRessourcesRepository;

    private final AutresRessourcesMapper autresRessourcesMapper;

    public AutresRessourcesService(AutresRessourcesRepository autresRessourcesRepository, AutresRessourcesMapper autresRessourcesMapper) {
        this.autresRessourcesRepository = autresRessourcesRepository;
        this.autresRessourcesMapper = autresRessourcesMapper;
    }

    /**
     * Save a autresRessources.
     *
     * @param autresRessourcesDTO the entity to save.
     * @return the persisted entity.
     */
    public AutresRessourcesDTO save(AutresRessourcesDTO autresRessourcesDTO) {
        LOG.debug("Request to save AutresRessources : {}", autresRessourcesDTO);
        AutresRessources autresRessources = autresRessourcesMapper.toEntity(autresRessourcesDTO);
        autresRessources = autresRessourcesRepository.save(autresRessources);
        return autresRessourcesMapper.toDto(autresRessources);
    }

    /**
     * Update a autresRessources.
     *
     * @param autresRessourcesDTO the entity to save.
     * @return the persisted entity.
     */
    public AutresRessourcesDTO update(AutresRessourcesDTO autresRessourcesDTO) {
        LOG.debug("Request to update AutresRessources : {}", autresRessourcesDTO);
        AutresRessources autresRessources = autresRessourcesMapper.toEntity(autresRessourcesDTO);
        autresRessources = autresRessourcesRepository.save(autresRessources);
        return autresRessourcesMapper.toDto(autresRessources);
    }

    /**
     * Partially update a autresRessources.
     *
     * @param autresRessourcesDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AutresRessourcesDTO> partialUpdate(AutresRessourcesDTO autresRessourcesDTO) {
        LOG.debug("Request to partially update AutresRessources : {}", autresRessourcesDTO);

        return autresRessourcesRepository
            .findById(autresRessourcesDTO.getId())
            .map(existingAutresRessources -> {
                autresRessourcesMapper.partialUpdate(existingAutresRessources, autresRessourcesDTO);

                return existingAutresRessources;
            })
            .map(autresRessourcesRepository::save)
            .map(autresRessourcesMapper::toDto);
    }

    /**
     * Get all the autresRessources.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AutresRessourcesDTO> findAll() {
        LOG.debug("Request to get all AutresRessources");
        return autresRessourcesRepository
            .findAll()
            .stream()
            .map(autresRessourcesMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one autresRessources by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AutresRessourcesDTO> findOne(Long id) {
        LOG.debug("Request to get AutresRessources : {}", id);
        return autresRessourcesRepository.findById(id).map(autresRessourcesMapper::toDto);
    }

    /**
     * Delete the autresRessources by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete AutresRessources : {}", id);
        autresRessourcesRepository.deleteById(id);
    }
}
