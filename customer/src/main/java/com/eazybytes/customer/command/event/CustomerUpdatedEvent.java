package com.eazybytes.customer.command.event;


import lombok.Data;

@Data
public class CustomerUpdatedEvent {

    private final String customerId;
    private final String name;
    private final String email;
    private final String mobileNumber;
    private final boolean activeSw;
}
