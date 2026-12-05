
package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.EquipmentEntity;

@Repository
public interface EquipmentRepository
        extends JpaRepository<EquipmentEntity, Long> {

}
