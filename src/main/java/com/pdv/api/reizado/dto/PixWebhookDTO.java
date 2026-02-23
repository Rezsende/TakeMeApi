package com.pdv.api.reizado.dto;

import lombok.Data;

@Data
public class PixWebhookDTO {
    private String id;
    private String event;
    private boolean devMode;
    private DataWrapper data;

    @Data
    public static class DataWrapper {
        private PixQrCode pixQrCode;
        private Payment payment;
    }

    @Data
    public static class PixQrCode {
        private String id;
        private String status;
        private double amount;
    }

    @Data
    public static class Payment {
        private double amount;
        private double fee;
        private String method;
    }
}
