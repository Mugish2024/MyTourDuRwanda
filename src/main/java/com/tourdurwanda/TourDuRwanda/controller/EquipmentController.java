package com.tourdurwanda.TourDuRwanda.controller;



import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tourdurwanda.TourDuRwanda.model.Equipment;
import com.tourdurwanda.TourDuRwanda.service.EquipmentService;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {

    @Autowired
    private EquipmentService equipmentService;

    @PostMapping
    public ResponseEntity<String> createEquipment(@RequestBody Equipment equipment) {
        String message = equipmentService.createEquipment(equipment);
        return ResponseEntity.ok(message);
    }

    @GetMapping
    public ResponseEntity<List<Equipment>> getAllEquipment() {
        List<Equipment> equipment = equipmentService.getAllEquipment();
        return ResponseEntity.ok(equipment);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEquipmentById(@PathVariable UUID id) {
        Optional<Equipment> equipment = equipmentService.getEquipmentById(id);
        if (equipment.isPresent()) {
            return ResponseEntity.ok(equipment.get());
        } else {
            return ResponseEntity.status(404).body("Equipment not found.");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateEquipment(@PathVariable UUID id, @RequestBody Equipment updatedEquipment) {
        String message = equipmentService.updateEquipment(id, updatedEquipment);
        if (message.equals("Equipment not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEquipment(@PathVariable UUID id) {
        String message = equipmentService.deleteEquipment(id);
        if (message.equals("Equipment not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }
}