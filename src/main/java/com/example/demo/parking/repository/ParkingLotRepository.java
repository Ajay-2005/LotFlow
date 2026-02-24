package com.example.demo.parking.repository;
import com.example.demo.parking.model.ParkingLot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParkingLotRepository extends JpaRepository<ParkingLot,Long>{
    boolean existsByName(String name);
    Optional<ParkingLot> findByName(String name);


}
