package com.qrcodegenerator.qrcgen.controller;

import com.qrcodegenerator.qrcgen.dto.qrCodeRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/qrcode")
public class qrCodeController {

    @PostMapping
    public ResponseEntity<> generate(@RequestBody qrCodeRequest request){
        return null;
    }
}
