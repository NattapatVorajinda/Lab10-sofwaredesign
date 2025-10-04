package com.cpLab10Sec3.DTO;

public record CustomerResponse (
		Long id, String name, String email, AddressResponse address){ }
