package com.bootcamp18.pokemonservice.util;

import io.minio.*;
import io.minio.errors.MinioException;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class MinioUtil {
    private final MinioClient minioClient;

    @Value("${minio.bucket.name}")
    private String bucketName;

    public String uploadMultipart(MultipartFile file, String fileName){
        String originalFileName = file.getOriginalFilename();
        String extention = "";
        if(originalFileName != null && originalFileName.contains(".")){
            extention = originalFileName.substring(originalFileName.lastIndexOf("."));
        }

        String finalName;
        if(fileName != null && !fileName.isEmpty()){
            finalName = fileName.contains(".") ? fileName : fileName + extention;
        }else {
            finalName = UUID.randomUUID().toString() + extention;
        }

        try (InputStream inputStream = file.getInputStream()){
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucketName)
                            .object(finalName)
                            .stream(inputStream, file.getSize(), -1L)
                            .contentType(file.getContentType())
                            .build()
            );
        }catch (Exception e){
            log.error("Gagal saat ke minio");
        }

        return fileName;
    }

    public void downloadFile(String objectName, HttpServletResponse response) throws MinioException {
        StatObjectResponse meta = minioClient.statObject(
                StatObjectArgs.builder()
                        .bucket(bucketName)
                        .object(objectName)
                        .build()
        );

        response.setContentType(meta.contentType());
        response.setHeader(
                "Content-Disposition",
                "attachment: filename=\"" + objectName + "\""
        );
        InputStream objectStream = minioClient.getObject(
                GetObjectArgs.builder()
                        .bucket(bucketName)
                        .object(objectName)
                        .build()
        );
        response.setContentLengthLong(meta.size());

        try (InputStream input = objectStream){
            input.transferTo(response.getOutputStream());
            response.getOutputStream().flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
