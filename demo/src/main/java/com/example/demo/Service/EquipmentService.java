
package com.example.demo.Service;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.EquipmentDAO;
import com.example.demo.Model.EquipmentEntity;

import java.util.List;

@Service
public class EquipmentService {

    private final EquipmentDAO dao;

    public EquipmentService(EquipmentDAO dao) {
        this.dao = dao;
    }

    public String add(EquipmentEntity entity) {
        dao.save(entity);
        return "Equipment added successfully";
    }

    public List<EquipmentEntity> getAllEquipment() {
        return dao.getAllEquipment();
    }

    public EquipmentEntity getEquipmentById(Long id) {
        return dao.getEquipmentById(id);
    }

    public EquipmentEntity updateEquipment(EquipmentEntity entity, Long id) {
        return dao.updateEquipment(entity, id);
    }

    public String deleteEquipment(Long id) {
        return dao.deleteEquipment(id);
    }
}
