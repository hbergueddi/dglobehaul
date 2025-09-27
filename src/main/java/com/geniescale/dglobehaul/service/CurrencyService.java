package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.CurrencyDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.CurrencyMapper;
import com.geniescale.dglobehaul.model.Currency;
import com.geniescale.dglobehaul.repository.CurrencyRepository;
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
public class CurrencyService {
    private final CurrencyRepository currencyRepository;
    private final CurrencyMapper currencyMapper;

    public CurrencyService(CurrencyRepository currencyRepository, CurrencyMapper currencyMapper) {
        this.currencyMapper = currencyMapper;
        this.currencyRepository = currencyRepository;
    }

    public CurrencyDTO save(CurrencyDTO currencyDTO) {
        Currency currency = currencyRepository.save(currencyMapper.toEntity(currencyDTO));
        return currencyMapper.toDto(currency);
    }

    public CurrencyDTO findById(Integer id) {
        Optional<Currency> currency = currencyRepository.findById(id);
        if (!currency.isPresent()) {
            throw new EntityNotFoundException("Currency not found");
        }
        return currencyMapper.toDto(currency.get());
    }

    public CurrencyDTO update(CurrencyDTO currencyDTO) {
        Optional<Currency> currency = currencyRepository.findById(currencyDTO.getId());
        if (!currency.isPresent()) {
            throw new EntityNotFoundException("Currency not found");
        }
        Currency currencyToUpdate = currencyMapper.toEntity(currencyDTO);
        return currencyMapper.toDto(currencyRepository.save(currencyToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<Currency> currency = currencyRepository.findById(id);
        if (!currency.isPresent()) {
            throw new EntityNotFoundException("Currency not found");
        }
        currencyRepository.delete(currency.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<CurrencyDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Currency> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Currency> page = currencyRepository.findAll(spec, pageable);
        return page.map(currencyMapper::toDto);
    }

    public List<CurrencyDTO> findAll() {
        return currencyMapper.toDtos(currencyRepository.findAll());
    }
}
