package com.pdv.api.reizado.service;

import org.springframework.http.MediaType; // ✅ IMPORT NECESSÁRIO
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.pdv.api.reizado.dto.PixQrCodeCreateRequest;
import com.pdv.api.reizado.dto.PixQrCodeCreateResponse;
import com.pdv.api.reizado.model.Venda;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PixService {

        private final WebClient abacatePayClient;

        public PixQrCodeCreateResponse criarPix(PixQrCodeCreateRequest request) {

                return abacatePayClient.post()
                                .uri("/pixQrCode/create")
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(request)
                                .retrieve()
                                .onStatus(org.springframework.http.HttpStatusCode::is4xxClientError,
                                                response -> response.bodyToMono(String.class)
                                                                .flatMap(body -> reactor.core.publisher.Mono
                                                                                .error(new RuntimeException(
                                                                                                "Erro na api pix (4xx): "
                                                                                                                + body))))
                                .onStatus(org.springframework.http.HttpStatusCode::is5xxServerError,
                                                response -> response.bodyToMono(String.class)
                                                                .flatMap(body -> reactor.core.publisher.Mono
                                                                                .error(new RuntimeException(
                                                                                                "Erro na api pix (5xx): "
                                                                                                                + body))))
                                .bodyToMono(PixQrCodeCreateResponse.class)
                                .block();
        }

}
