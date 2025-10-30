package com.tourdurwanda.TourDuRwanda.service;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tourdurwanda.TourDuRwanda.Repository.EquipmentRepository;
import com.tourdurwanda.TourDuRwanda.model.Equipment;

@Service
public class EquipmentService {

    @Autowired
    private EquipmentRepository equipmentRepository;

    public String createEquipment(Equipment equipment) {
        if (equipmentRepository.existsByNameAndCyclistId(
            equipment.getName(),
            equipment.getCyclist().getId()
        )) {
            return "Equipment already exists for this cyclist.";
        }
        equipmentRepository.save(equipment);
        return "Equipment saved successfully.";
    }

    public List<Equipment> getAllEquipment() {
        return equipmentRepository.findAll();
    }

    public Optional<Equipment> getEquipmentById(UUID id) {
        return equipmentRepository.findById(id);
    }

    public String updateEquipment(UUID id, Equipment updatedEquipment) {
        Optional<Equipment> existingEquipment = equipmentRepository.findById(id);
        if (existingEquipment.isPresent()) {
            Equipment equipment = existingEquipment.get();
            equipment.setName(updatedEquipment.getName());
            equipment.setType(updatedEquipment.getType());
            equipment.setCyclist(updatedEquipment.getCyclist());
            equipmentRepository.save(equipment);
            return "Equipment updated successfully.";
        } else {
            return "Equipment not found.";
        }
    }

    public String deleteEquipment(UUID id) {
        if (equipmentRepository.existsById(id)) {
            equipmentRepository.deleteById(id);
            return "Equipment deleted successfully.";
        } else {
            return "Equipment not found.";
        }
    }
}