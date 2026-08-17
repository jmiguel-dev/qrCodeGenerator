package com.qrcodegenerator.qrcgen.controller;

import com.google.zxing.WriterException;
import com.qrcodegenerator.qrcgen.dto.qrCodeRequest;
import com.qrcodegenerator.qrcgen.dto.qrCodeResponse;
import com.qrcodegenerator.qrcgen.services.qrCodeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/qrcode")
public class qrCodeController {

    private final qrCodeService qrCodeGeneratorService;

    public qrCodeController(qrCodeService qrCodeService){
        this.qrCodeGeneratorService = qrCodeService;
    }

    @PostMapping
    public ResponseEntity<qrCodeResponse> generate(@RequestBody qrCodeRequest request) throws IOException, WriterException {
        try{
            qrCodeResponse response = this.qrCodeGeneratorService.generateAndUploadQrCode(request.text());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

}
