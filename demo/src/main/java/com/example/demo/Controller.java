package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class Controller {
    @Autowired
    Servise servise;

    @PostMapping(value = "/SendPhoto")
    public String postMethodName(@RequestParam("file") MultipartFile file,
                                 @RequestParam("description") String description) {
        String fileName = servise.savephoto(file, description);
        System.out.println("originalFilename = " + file.getOriginalFilename());
        System.out.println("contentType = " + file.getContentType());
        if (fileName == null) {
            return "Файл не сохранен";
        }

        servise.saveDiscription(description, fileName);
        return "entity";
    }

    @GetMapping("/getphoto/{description}")
    public ResponseEntity<Resource> getPhoto(@PathVariable String description) {
        UrlResource resource = servise.getPhotoByDescription(description);
        if (resource == null || !resource.exists()) {
            return ResponseEntity.notFound().build();
        }
        

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }
}