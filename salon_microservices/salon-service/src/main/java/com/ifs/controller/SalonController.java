package com.ifs.controller;

import com.ifs.mapper.SalonMapper;
import com.ifs.model.Salon;
import com.ifs.payload.dto.SalonDTO;
import com.ifs.payload.dto.UserDTO;
import com.ifs.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salons")
@RequiredArgsConstructor
public class SalonController {

    private final SalonService salonService;

    @PostMapping
    public ResponseEntity<SalonDTO> createSalon(@RequestBody SalonDTO salonDTO) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);
        Salon salon = salonService.createSalon(salonDTO, userDTO);
        SalonDTO salonDTO1 = SalonMapper.mapToDTO(salon);
        return ResponseEntity.ok(salonDTO1);

    }

        @PatchMapping("/{id}")
        public ResponseEntity<SalonDTO> updateSalon (
                @PathVariable("id") Long salonId,
                @RequestBody SalonDTO salonDTO) throws Exception {
            UserDTO userDTO= new UserDTO();
            userDTO.setId(1L);
            Salon salon= salonService.updateSalon(salonDTO,userDTO,salonId);
            SalonDTO salonDTO1= SalonMapper.mapToDTO(salon);
            return ResponseEntity.ok(salonDTO1);
    }

    @GetMapping()
    public ResponseEntity<List<SalonDTO>> getSalons () throws Exception {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);
        List<Salon> salons = salonService.getSalons();

        List<SalonDTO> salonDTOS = salons.stream().map((salon)->
            {
            SalonDTO salonDTO= SalonMapper.mapToDTO(salon);
            return salonDTO;
            }
            ).toList();

        return ResponseEntity.ok(salonDTOS);

    }


    @GetMapping("/{salonId}")
    public ResponseEntity<SalonDTO> getSalonById (
            @PathVariable long salonId
    ) throws Exception {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);

        Salon salon = salonService.getSalonById(salonId);

        SalonDTO salonDTO = SalonMapper.mapToDTO(salon);

        return ResponseEntity.ok(salonDTO);

    }

    @GetMapping("/search")
    public ResponseEntity<List<SalonDTO>>searchSalons (
            @RequestParam("city") String city
    ) throws Exception {

        List<Salon> salons = salonService.searchSalonBYCity(city);

        List<SalonDTO> salonDTOS = salons.stream().map((salon) ->
                {
                    SalonDTO salonDTO = SalonMapper.mapToDTO(salon);
                    return salonDTO;
                }
        ).toList();

        return ResponseEntity.ok(salonDTOS);
    }

    @GetMapping("/owner")
    public ResponseEntity<SalonDTO> getSalonByOwnerId (
            @PathVariable long salonId
    ) throws Exception {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);

        Salon salon = salonService.getSalonByOwnerId(userDTO.getId());

        SalonDTO salonDTO = SalonMapper.mapToDTO(salon);

        return ResponseEntity.ok(salonDTO);
    }





}
