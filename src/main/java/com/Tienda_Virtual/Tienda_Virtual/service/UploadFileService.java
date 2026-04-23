package com.Tienda_Virtual.Tienda_Virtual.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadFileService {
    private String folder = "src/main/resources/static/images/";

    public String saveImage(MultipartFile file) throws IOException {
        if (!file.isEmpty()) {
            byte[] bytes = file.getBytes();
            Path path = Paths.get(folder + file.getOriginalFilename());
            // Ensure directory exists
            File dir = new File(folder);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            Files.write(path, bytes);
            return file.getOriginalFilename();
        }
        return "LogoUTP.png";
    }

    public void deleteImage(String nombre){
        String ruta = "src/main/resources/static/images/";
        File file= new File(ruta+nombre);
        file.delete();
    }
}
