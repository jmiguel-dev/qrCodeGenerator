package com.qrcodegenerator.qrcgen.services;

import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.qrcodegenerator.qrcgen.dto.qrCodeResponse;
import com.qrcodegenerator.qrcgen.ports.storagePort;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.UUID;

@Service
public class qrCodeService {
    private final storagePort storage;

    public qrCodeService(storagePort storage){
        this.storage = storage;
    }

    public qrCodeResponse generateAndUploadQrCode(String text) throws WriterException, IOException {
        QRCodeWriter qrWritter = new QRCodeWriter();
        BitMatrix btMatrix = qrWritter.encode(text, com.google.zxing.BarcodeFormat.QR_CODE, 200, 200);

        ByteArrayOutputStream pngOutputStream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(btMatrix,"PNG", pngOutputStream);
        byte[] pngQrCodeData = pngOutputStream.toByteArray();

        String url = storage.uploadFile(pngQrCodeData, UUID.randomUUID().toString(),"image/png" );

        return new qrCodeResponse(url);
    }
}
