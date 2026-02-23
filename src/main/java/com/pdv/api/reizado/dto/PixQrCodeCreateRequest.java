package com.pdv.api.reizado.dto;

import lombok.Data;

@Data
public class PixQrCodeCreateRequest {
    private double amount;
    private int expiresIn;
    private String description;
    private Customer customer;
    private Metadata metadata;

    @Data
    public static class Customer {
        private String name;
        private String cellphone;
        private String email;
        private String taxId;
    }

    @Data
    public static class Metadata {
        private String externalId;
    }
}
