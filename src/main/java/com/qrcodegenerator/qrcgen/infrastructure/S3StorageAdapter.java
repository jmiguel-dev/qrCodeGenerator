package com.qrcodegenerator.qrcgen.infrastructure;

import com.qrcodegenerator.qrcgen.ports.storagePort;
import software.amazon.awssdk.services.s3.internal.handlers.ObjectMetadataInterceptor;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.ByteArrayInputStream;

public class S3StorageAdapter implements storagePort {
    private final AmazonS3 s3Client;
    private final String bucketName;


    public S3StorageAdapter(AmazonS3 s3Client, String bucketName){
        this.s3Client = s3Client;
        this.bucketName = bucketName;
    }

    @Override
    public String uploadFile(byte[] fileData,String fileName, String contentType){
        ObjectMetadata mt = new ObjectMetadata();
        mt.setContentLength(fileData.length);
        mt.setContentType(contentType);

        ByteArrayInputStream iptStream = new ByteArrayInputStream(fileData);
        PutObjectRequest request = new PutObjectRequest(bucketName, fileName, iptStream);
        s3Client.putObject(request);
    }
}
