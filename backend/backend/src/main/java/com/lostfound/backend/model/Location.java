package com.lostfound.backend.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Location {

    private String address;

    private Double latitude;

    private Double longitude;
}