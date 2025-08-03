package m2gdil.ugb.sat.service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import m2gdil.ugb.sat.domain.Diplomes;
import m2gdil.ugb.sat.repository.DiplomesRepository;
import m2gdil.ugb.sat.service.dto.DiplomesDTO;
import m2gdil.ugb.sat.service.mapper.DiplomesMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link m2gdil.ugb.sat.domain.Diplomes}.
 */
@Service
@Transactional
public class DiplomesService {

    private static final Logger LOG = LoggerFactory.getLogger(DiplomesService.class);

    private final DiplomesRepository diplomesRepository;

    private final DiplomesMapper diplomesMapper;

    public DiplomesService(DiplomesRepository diplomesRepository, DiplomesMapper diplomesMapper) {
        this.diplomesRepository = diplomesRepository;
        this.diplomesMapper = diplomesMapper;
    }

    /**
     * Save a diplomes.
     *
     * @param diplomesDTO the entity to save.
     * @return the persisted entity.
     */
    public DiplomesDTO save(DiplomesDTO diplomesDTO) {
        LOG.debug("Request to save Diplomes : {}", diplomesDTO);
        Diplomes diplomes = diplomesMapper.toEntity(diplomesDTO);
        diplomes = diplomesRepository.save(diplomes);
        return diplomesMapper.toDto(diplomes);
    }

    /**
     * Update a diplomes.
     *
     * @param diplomesDTO the entity to save.
     * @return the persisted entity.
     */
    public DiplomesDTO update(DiplomesDTO diplomesDTO) {
        LOG.debug("Request to update Diplomes : {}", diplomesDTO);
        Diplomes diplomes = diplomesMapper.toEntity(diplomesDTO);
        diplomes = diplomesRepository.save(diplomes);
        return diplomesMapper.toDto(diplomes);
    }

    /**
     * Partially update a diplomes.
     *
     * @param diplomesDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<DiplomesDTO> partialUpdate(DiplomesDTO diplomesDTO) {
        LOG.debug("Request to partially update Diplomes : {}", diplomesDTO);

        return diplomesRepository
            .findById(diplomesDTO.getId())
            .map(existingDiplomes -> {
                diplomesMapper.partialUpdate(existingDiplomes, diplomesDTO);

                return existingDiplomes;
            })
            .map(diplomesRepository::save)
            .map(diplomesMapper::toDto);
    }

    /**
     * Get all the diplomes.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DiplomesDTO> findAll() {
        LOG.debug("Request to get all Diplomes");
        return diplomesRepository.findAll().stream().map(diplomesMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one diplomes by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<DiplomesDTO> findOne(Long id) {
        LOG.debug("Request to get Diplomes : {}", id);
        return diplomesRepository.findById(id).map(diplomesMapper::toDto);
    }

    /**
     * Delete the diplomes by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Diplomes : {}", id);
        diplomesRepository.deleteById(id);
    }
}
