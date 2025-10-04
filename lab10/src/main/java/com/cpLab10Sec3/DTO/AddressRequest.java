package com.cpLab10Sec3.DTO;

public record AddressRequest(
        String line1,
        String line2,
        String city,
        String state,
        String postalCode,
        String country
) {}
