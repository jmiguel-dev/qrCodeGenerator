package com.qrcodegenerator.qrcgen.ports;

public interface storagePort {
    String uploadFile(byte[] fileData,String fileName, String contentType);
}
