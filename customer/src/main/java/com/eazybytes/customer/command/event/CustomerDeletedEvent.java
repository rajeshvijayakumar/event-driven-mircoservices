package com.eazybytes.customer.command.event;


import lombok.Data;

@Data
public class CustomerDeletedEvent {

    private final String customerId;
    private final boolean activeSw;
}
