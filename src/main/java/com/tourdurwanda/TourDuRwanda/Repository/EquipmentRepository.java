package com.tourdurwanda.TourDuRwanda.Repository;



import com.tourdurwanda.TourDuRwanda.model.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface EquipmentRepository extends JpaRepository<Equipment, UUID> {
    boolean existsByNameAndCyclistId(String name, UUID cyclistId);
}