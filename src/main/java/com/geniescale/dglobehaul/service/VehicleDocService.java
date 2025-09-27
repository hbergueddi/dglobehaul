package com.geniescale.dglobehaul.service;

import com.geniescale.dglobehaul.Util.FileStorage;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.dto.VehicleDocDTO;
import com.geniescale.dglobehaul.mapper.VehicleDocMapper;
import com.geniescale.dglobehaul.model.VehicleDoc;
import com.geniescale.dglobehaul.repository.DocTypeRepository;
import com.geniescale.dglobehaul.repository.VehicleDocRepository;
import com.geniescale.dglobehaul.repository.VehicleRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleDocService {
    private final VehicleDocRepository vehicleDocRepository;
    private final VehicleDocMapper vehicleDocMapper;

    private final VehicleRepository vehicleRepository;

    private final DocTypeRepository docTypeRepository;

   public VehicleDocService(VehicleDocRepository vehicleDocRepository, VehicleDocMapper vehicleDocMapper, VehicleRepository vehicleRepository, DocTypeRepository docTypeRepository) {
       this.vehicleRepository = vehicleRepository;
       this.docTypeRepository = docTypeRepository;
       this.vehicleDocRepository = vehicleDocRepository;
       this.vehicleDocMapper = vehicleDocMapper;
   }

    public VehicleDocDTO save(VehicleDocDTO vehicleDocDTO, MultipartFile file) {
        VehicleDoc vehicleDoc = vehicleDocMapper.toEntity(vehicleDocDTO);
        FileStorage fileStorage = new FileStorage("src/main/resources/uploads/vehicleDocs");
        String fileName = fileStorage.storeFile(file);
        vehicleDoc.setUrl(fileName);
        System.out.println("vehicle id=====================>" +vehicleDocDTO.getVehicleDTO().getId());
        vehicleDoc.setVehicle(vehicleRepository.findById(vehicleDocDTO.getVehicleDTO().getId()).get());
        vehicleDoc.setDocType(docTypeRepository.findById(vehicleDocDTO.getDocTypeDTO().getId()).get());
        VehicleDoc saveVehicleDoc = vehicleDocRepository.save(vehicleDoc);
        VehicleDocDTO vehicleDocDTO1 = vehicleDocMapper.toDTO(saveVehicleDoc);
        vehicleDocDTO1.setVehicleDTO(vehicleDocDTO.getVehicleDTO());
        return vehicleDocDTO1;
    }

    public VehicleDocDTO update(VehicleDocDTO vehicleDocDTO, MultipartFile file){
        Optional<VehicleDoc> optionalVehicleDocDTO = vehicleDocRepository.findById(vehicleDocDTO.getId());
        if (!optionalVehicleDocDTO.isPresent()) {
            throw new EntityNotFoundException("Vehicle not found");
        }
        VehicleDoc vehicleDoc= vehicleDocMapper.toEntity(vehicleDocDTO);
        FileStorage fileStorage = new FileStorage("src/main/resources/uploads/vehicleDocs");
        String fileName = fileStorage.storeFile(file);
        vehicleDoc.setUrl(fileName);
        vehicleDoc.setVehicle(  vehicleRepository.findById(vehicleDocDTO.getVehicleDTO().getId()).get());
        vehicleDoc.setDocType(docTypeRepository.findById(vehicleDocDTO.getDocTypeDTO().getId()).get());
        VehicleDoc updatedDriverDoc = vehicleDocRepository.save(vehicleDoc);
        return vehicleDocMapper.toDTO(updatedDriverDoc);
    }
    public ResponseMessage delete(Integer vehicleDocId) {
        Optional<VehicleDoc> optionalVehicleDocDTO = vehicleDocRepository.findById(vehicleDocId);
        if (!optionalVehicleDocDTO.isPresent()) {
            throw new EntityNotFoundException("Vehicle not found");
        }
        vehicleDocRepository.delete(optionalVehicleDocDTO.get());
        FileStorage fileStorage = new FileStorage("src/main/resources/uploads/driverDocs");
        fileStorage.deleteFile(optionalVehicleDocDTO.get().getUrl());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public List<VehicleDocDTO> findAllByDriverId(Integer driverId) {
        return vehicleDocMapper.toDTOList(vehicleDocRepository.findAllByVehicleId(driverId));
    }
    public VehicleDocDTO findById(Integer vehicleDocId) {
        Optional<VehicleDoc> optionalVehicleDocDTO = vehicleDocRepository.findById(vehicleDocId);
        if (!optionalVehicleDocDTO.isPresent()) {
            throw new EntityNotFoundException("Vehicle not found");
        }
        return vehicleDocMapper.toDTO(optionalVehicleDocDTO.get());
    }


}
