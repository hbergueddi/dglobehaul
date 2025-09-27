package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.PaymentMethodDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.PaymentMethodMapper;
import com.geniescale.dglobehaul.model.PaymentMethod;
import com.geniescale.dglobehaul.repository.PaymentMethodRepository;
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
public class PaymentMethodService {
    private final PaymentMethodRepository paymentMethodRepository;
    private final PaymentMethodMapper paymentMethodMapper;

    public PaymentMethodService(PaymentMethodRepository paymentMethodRepository, PaymentMethodMapper paymentMethodMapper) {
        this.paymentMethodMapper = paymentMethodMapper;
        this.paymentMethodRepository = paymentMethodRepository;
    }

    public PaymentMethodDTO save(PaymentMethodDTO paymentMethodDTO) {
        PaymentMethod paymentMethod = paymentMethodRepository.save(paymentMethodMapper.toEntity(paymentMethodDTO));
        return paymentMethodMapper.toDto(paymentMethod);
    }

    public PaymentMethodDTO findById(Integer id) {
        Optional<PaymentMethod> paymentMethod = paymentMethodRepository.findById(id);
        if (!paymentMethod.isPresent()) {
            throw new EntityNotFoundException("PaymentMethod not found");
        }
        return paymentMethodMapper.toDto(paymentMethod.get());
    }

    public PaymentMethodDTO update(PaymentMethodDTO paymentMethodDTO) {
        Optional<PaymentMethod> paymentMethod = paymentMethodRepository.findById(paymentMethodDTO.getId());
        if (!paymentMethod.isPresent()) {
            throw new EntityNotFoundException("PaymentMethod not found");
        }
        PaymentMethod paymentMethodToUpdate = paymentMethodMapper.toEntity(paymentMethodDTO);
        return paymentMethodMapper.toDto(paymentMethodRepository.save(paymentMethodToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<PaymentMethod> paymentMethod = paymentMethodRepository.findById(id);
        if (!paymentMethod.isPresent()) {
            throw new EntityNotFoundException("PaymentMethod not found");
        }
        paymentMethodRepository.delete(paymentMethod.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<PaymentMethodDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<PaymentMethod> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<PaymentMethod> page = paymentMethodRepository.findAll(spec, pageable);
        return page.map(paymentMethodMapper::toDto);
    }

    public List<PaymentMethodDTO> findAll() {
        return paymentMethodMapper.toDtos(paymentMethodRepository.findAll());
    }
}
