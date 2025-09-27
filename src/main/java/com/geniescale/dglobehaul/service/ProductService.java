package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.ProductDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.ProductMapper;
import com.geniescale.dglobehaul.model.Product;
import com.geniescale.dglobehaul.repository.ProductRepository;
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
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productMapper = productMapper;
        this.productRepository = productRepository;
    }

    public ProductDTO save(ProductDTO productDTO) {
        Product product = productRepository.save(productMapper.toEntity(productDTO));
        return productMapper.toDto(product);
    }

    public ProductDTO findById(Integer id) {
        Optional<Product> product = productRepository.findById(id);
        if (!product.isPresent()) {
            throw new EntityNotFoundException("Product not found");
        }
        return productMapper.toDto(product.get());
    }

    public ProductDTO update(ProductDTO productDTO) {
        Optional<Product> product = productRepository.findById(productDTO.getId());
        if (!product.isPresent()) {
            throw new EntityNotFoundException("Product not found");
        }
        Product productToUpdate = productMapper.toEntity(productDTO);
        return productMapper.toDto(productRepository.save(productToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<Product> product = productRepository.findById(id);
        if (!product.isPresent()) {
            throw new EntityNotFoundException("Product not found");
        }
        productRepository.delete(product.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<ProductDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Product> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Product> page = productRepository.findAll(spec, pageable);
        return page.map(productMapper::toDto);
    }

    public List<ProductDTO> findAll() {
        return productMapper.toDtos(productRepository.findAll());
    }
}
