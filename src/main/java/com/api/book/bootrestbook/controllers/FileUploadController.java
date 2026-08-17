package com.api.book.bootrestbook.controllers;

import com.api.book.bootrestbook.controllers.helper.FileUploadHelper;
import jakarta.servlet.Servlet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
public class FileUploadController {

    @Autowired
    private FileUploadHelper fileUploadHelper;

    @PostMapping("/upload-file")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
//        System.out.println("Uploading file: " + file.getOriginalFilename());
//        System.out.println("Uploading file: " + file.getSize());
//        System.out.println("Uploading file: " + file.getContentType());
//        System.out.println("Uploading file: " + file.getName());

        try{
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        if(!file.getContentType().equals("image/jpeg")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("only jpeg content type are allowed");
        }

       boolean f = fileUploadHelper.uploadFile(file);
        if(f){
//            return ResponseEntity.ok().body("File uploaded successfully");

            return ResponseEntity.ok(ServletUriComponentsBuilder.fromCurrentContextPath().path("/image/").path(file.getOriginalFilename()).toUriString());
        }

        }catch (Exception e){
            e.printStackTrace();
            System.out.println("hello error");
        }
        //file upload the code means upload directory

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("File upload failed");
    }

}
