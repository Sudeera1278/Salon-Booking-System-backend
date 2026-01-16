package com.ifs.service;

import com.ifs.dto.CategoryDTO;
import com.ifs.dto.SalonDTO;
import com.ifs.dto.ServiceDTO;
import com.ifs.model.ServiceOffering;

import java.util.Set;

public interface ServiceOfferingService {

    ServiceOffering createService(SalonDTO salonDTO,
                                         ServiceDTO serviceDTO,
                                         CategoryDTO categoryDTO);

    ServiceOffering updateService(Long serviceId, ServiceOffering service) throws Exception;

    Set<ServiceOffering> getAllServiceBySalonId(Long salonId, Long CategoryId);

    Set<ServiceOffering> getServicesByIds(Set<Long>ids);

    ServiceOffering getServiceById(Long id) throws Exception;
}
