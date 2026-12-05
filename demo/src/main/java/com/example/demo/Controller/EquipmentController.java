
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.example.demo.Model.EquipmentEntity;
import com.example.demo.Service.EquipmentService;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class EquipmentController {

    private final EquipmentService service;

    public EquipmentController(EquipmentService service) {
        this.service = service;
    }

    @PostMapping("/api/camera-equipment")
    public String addEquipment(@RequestBody EquipmentEntity entity) {
        return service.add(entity);
    }

    @GetMapping("/api/camera-equipment")
    public List<EquipmentEntity> getAllEquipment() {
        return service.getAllEquipment();
    }

    @GetMapping("/api/camera-equipment/{id}")
    public EquipmentEntity getEquipment(@PathVariable Long id) {
        return service.getEquipmentById(id);
    }

    @PutMapping("/api/camera-equipment/{id}")
    public EquipmentEntity updateEquipment(
            @RequestBody EquipmentEntity entity,
            @PathVariable Long id) {

        return service.updateEquipment(entity, id);
    }

    @DeleteMapping("/api/camera-equipment/{id}")
    public String deleteEquipment(@PathVariable Long id) {
        return service.deleteEquipment(id);
    }
}
