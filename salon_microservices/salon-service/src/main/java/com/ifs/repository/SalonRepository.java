package com.ifs.repository;

import com.ifs.model.Salon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SalonRepository extends JpaRepository<Salon,Long> {

    Salon findSalonById(Long SalonId);

    @Query("SELECT s FROM Salon s WHERE " +
            "(LOWER(s.city) LIKE lower(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(s.name) LIKE lower(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(s.address) LIKE lower(CONCAT('%', :keyword, '%')))")

    List<Salon> searchSalon(@Param("keyword") String keyword);
    List<Salon> findByOwnerId(Long ownerId);



}
