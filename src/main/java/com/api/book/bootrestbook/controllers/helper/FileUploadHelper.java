package com.api.book.bootrestbook.controllers.helper;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Component
public class FileUploadHelper {

//    public final String UPOLAD_DIR="C:\\Users\\ankur\\IdeaProjects\\bootrestbook\\src\\main\\resources\\static\\image";
    public final String UPLOAD_DIR=new ClassPathResource("static/image").getFile().getAbsolutePath();

    public FileUploadHelper() throws IOException {};

    public boolean uploadFile(MultipartFile file){
        boolean flag=false;

        try{
//            InputStream is =file.getInputStream();
//            byte data[] = new byte[is.available()];
//            is.read(data);
//
//            FileOutputStream fos = new FileOutputStream(UPLOAD_DIR+"/"+file.getOriginalFilename());
//            fos.write(data);
//            fos.flush();
//            fos.close();
//            flag=true;

            Files.copy(file.getInputStream(), Paths.get(UPLOAD_DIR+File.separator+file.getOriginalFilename()), StandardCopyOption.REPLACE_EXISTING);
            flag=true;


        }catch(Exception e){

        }

        return  flag;
    }
}
