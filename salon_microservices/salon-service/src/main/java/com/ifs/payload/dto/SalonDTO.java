package com.ifs.payload.dto;
import lombok.Data;
import lombok.Getter;

import java.time.LocalTime;
import java.util.List;

@Data
@Getter
public class SalonDTO {

    private long id;
    private String name;
    private List<String> images;
    private String address;
    private String phoneNumber;
    private String email;
    private String city;
    private Long ownerId;
    private LocalTime openTime;
    private LocalTime closeTime;


}
