package com.ifs.repository;

import com.ifs.model.ServiceOffering;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.Set;

public interface ServiceOfferingRepository extends JpaRepository<ServiceOffering,Long>{

    Set<ServiceOffering> findBySalonId(Long salonId);
}
