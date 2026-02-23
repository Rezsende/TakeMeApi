package com.pdv.api.reizado.dto;

import lombok.Data;

@Data
public class PixQrCodeCreateResponse {
    private DataResponse data;
    private String error;

    @Data
    public static class DataResponse {
        private String id;
        private Double amount;
        private String status;
        private boolean devMode;
        private String brCode;
        private String brCodeBase64;
        private Double platformFee;
        private String createdAt;
        private String updatedAt;
        private String expiresAt;
    }
}
