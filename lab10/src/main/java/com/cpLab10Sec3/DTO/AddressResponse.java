package com.cpLab10Sec3.DTO;

public record AddressResponse(
		long id, String line1,String line2, String city, String state , String postalCode, String country) {}
 