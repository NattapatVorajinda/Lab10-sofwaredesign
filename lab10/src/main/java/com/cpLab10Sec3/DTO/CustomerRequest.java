package com.cpLab10Sec3.DTO;

public record CustomerRequest(
		String name, String email, AddressRequest address) {}
