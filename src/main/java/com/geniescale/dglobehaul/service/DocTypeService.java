package com.geniescale.dglobehaul.service;

import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.DocTypeDTO;
import com.geniescale.dglobehaul.dto.DocTypeDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.DocTypeMapper;
import com.geniescale.dglobehaul.mapper.DocTypeMapper;
import com.geniescale.dglobehaul.model.DocType;
import com.geniescale.dglobehaul.model.DocType;
import com.geniescale.dglobehaul.repository.DocTypeRepository;
import com.geniescale.dglobehaul.repository.DocTypeRepository;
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
public class DocTypeService {
    private final DocTypeRepository docTypeRepository;
    private final DocTypeMapper docTypeMapper;

    public DocTypeService(DocTypeRepository docTypeRepository, DocTypeMapper docTypeMapper) {
        this.docTypeMapper = docTypeMapper;
        this.docTypeRepository = docTypeRepository;
    }

    public DocTypeDTO save(DocTypeDTO docTypeDTO) {
        DocType docType = docTypeRepository.save(docTypeMapper.toEntity(docTypeDTO));
        return docTypeMapper.toDto(docType);
    }

    public DocTypeDTO findById(Integer id) {
        Optional<DocType> docType = docTypeRepository.findById(id);
        if (!docType.isPresent()) {
            throw new EntityNotFoundException("DocType not found");
        }
        return docTypeMapper.toDto(docType.get());
    }

    public DocTypeDTO update(DocTypeDTO docTypeDTO) {
        Optional<DocType> docType = docTypeRepository.findById(docTypeDTO.getId());
        if (!docType.isPresent()) {
            throw new EntityNotFoundException("DocType not found");
        }
        DocType docTypeToUpdate = docTypeMapper.toEntity(docTypeDTO);
        return docTypeMapper.toDto(docTypeRepository.save(docTypeToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<DocType> docType = docTypeRepository.findById(id);
        if (!docType.isPresent()) {
            throw new EntityNotFoundException("DocType not found");
        }
        docTypeRepository.delete(docType.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<DocTypeDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<DocType> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<DocType> page = docTypeRepository.findAll(spec, pageable);
        return page.map(docTypeMapper::toDto);
    }

    public List<DocTypeDTO> findAll() {
        return docTypeMapper.toDtos(docTypeRepository.findAll());
    }

}
