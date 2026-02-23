package com.pdv.api.reizado.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pdv.api.reizado.dto.PixQrCodeCreateRequest;
import com.pdv.api.reizado.dto.PixQrCodeCreateResponse;
import com.pdv.api.reizado.service.PixService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/pix")
@RequiredArgsConstructor
public class PixController {

    private final PixService pixService;

    @PostMapping("/criar")
    public PixQrCodeCreateResponse criar(@RequestBody PixQrCodeCreateRequest request) {
        return pixService.criarPix(request);
    }
}
