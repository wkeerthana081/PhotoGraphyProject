
package com.example.demo.DAO;

import org.springframework.stereotype.Component;

import com.example.demo.Repository.EquipmentRepository;
import com.example.demo.Model.EquipmentEntity;

import java.util.List;

@Component
public class EquipmentDAO {

    private final EquipmentRepository repository;

    public EquipmentDAO(EquipmentRepository repository) {
        this.repository = repository;
    }

    public EquipmentEntity save(EquipmentEntity entity) {
        return repository.save(entity);
    }

    public List<EquipmentEntity> getAllEquipment() {
        return repository.findAll();
    }

    public EquipmentEntity getEquipmentById(Long id) {
        return repository.findById(id).orElseThrow(
            () -> new RuntimeException("Equipment not found with id: " + id)
        );
    }

    public EquipmentEntity updateEquipment(EquipmentEntity entity, Long id) {

        EquipmentEntity oldData = repository.findById(id).orElseThrow(
            () -> new RuntimeException("Equipment not found with id: " + id)
        );

        oldData.setEquipmentName(entity.getEquipmentName());
        oldData.setBrand(entity.getBrand());
        oldData.setModelNumber(entity.getModelNumber());
        oldData.setEquipmentType(entity.getEquipmentType());
        oldData.setRentalPricePerDay(entity.getRentalPricePerDay());
        oldData.setSecurityDeposit(entity.getSecurityDeposit());
        oldData.setStockQuantity(entity.getStockQuantity());
        oldData.setEquipmentStatus(entity.getEquipmentStatus());

        return repository.save(oldData);
    }

    public String deleteEquipment(Long id) {

        EquipmentEntity oldData = repository.findById(id).orElseThrow(
            () -> new RuntimeException("Equipment not found with id: " + id)
        );

        repository.delete(oldData);

        return "Equipment Deleted Successfully";
    }
}
