package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.ActionDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.ActionMapper;
import com.geniescale.dglobehaul.model.Action;
import com.geniescale.dglobehaul.repository.ActionRepository;
import com.geniescale.dglobehaul.specification.GenericSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ActionService {
    private final ActionRepository actionRepository;
    private final ActionMapper actionMapper;

    public ActionService(ActionRepository actionRepository, ActionMapper actionMapper) {
        this.actionMapper = actionMapper;
        this.actionRepository = actionRepository;
    }

    public ActionDTO save(ActionDTO actionDTO) {
        Action action = actionRepository.save(actionMapper.toEntity(actionDTO));
        return actionMapper.toDto(action);
    }

    public ActionDTO findById(Integer id) {
        Optional<Action> action = actionRepository.findById(id);
        if (!action.isPresent()) {
            throw new EntityNotFoundException("Action not found");
        }
        return actionMapper.toDto(action.get());
    }

    public ActionDTO update(ActionDTO actionDTO) {
        Optional<Action> action = actionRepository.findById(actionDTO.getId());
        if (!action.isPresent()) {
            throw new EntityNotFoundException("Action not found");
        }
        Action actionToUpdate = actionMapper.toEntity(actionDTO);
        return actionMapper.toDto(actionRepository.save(actionToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<Action> action = actionRepository.findById(id);
        if (!action.isPresent()) {
            throw new EntityNotFoundException("Action not found");
        }
        actionRepository.delete(action.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<ActionDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Action> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Action> page = actionRepository.findAll(spec, pageable);
        return page.map(actionMapper::toDto);
    }

    public List<ActionDTO> findAll() {
        return actionMapper.toDtos(actionRepository.findAll());
    }
}
