package com.pristine.dropify.repository;

import com.pristine.dropify.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    @Query("SELECT c FROM Car c WHERE c.userId = :userId and c.recordVersion > 0")
    List<Car> findCarsByUserId(@Param("userId") Long userId);

}
