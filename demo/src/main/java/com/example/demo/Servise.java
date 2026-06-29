package com.example.demo;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ibm.icu.text.Transliterator;


@Service
public class Servise {
    @Autowired
    Rep discription_Repository;
     public static final String CYRILLIC_TO_LATIN = "Cyrillic-Latin";
    private final Path path = Path.of("E:/практика/demo/src/main/resources".replaceAll("\\\\", "/"));


    public String savephoto(MultipartFile file, String description) {
        if (file == null || file.isEmpty()) {
            return null;
        }
      

        try {
           

            String safeDescription = (description == null) ? "no_description"
                    : description.replaceAll("[^a-zA-Z0-9а-яА-ЯёЁ]", "_");

            String originalFilename = file.getOriginalFilename();
            if (originalFilename == null || originalFilename.isBlank()) {
                originalFilename = "file";
            } else {
                originalFilename = originalFilename.replaceAll("[\\\\/]", "_");
            }
             Transliterator toLatinTrans = Transliterator.getInstance(CYRILLIC_TO_LATIN);
             String true_description= toLatinTrans.transliterate(safeDescription);
                System.out.println("описание файла"+true_description);
           
                System.out.println("описание файла"+true_description);

         
            String fileName = true_description + "_" + UUID.randomUUID() + "_" + originalFilename;
           Path filePath = path.resolve(fileName);
          

          
            file.transferTo(filePath.toFile());

            return fileName;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String saveDiscription(String true_description, String fileName) {
        Discription_Entyti discription_Entyti = new Discription_Entyti();
        discription_Entyti.discription = true_description;
        discription_Entyti.fileName = fileName;
        try {
          
            discription_Repository.save(discription_Entyti);
            return "Описание сохранено: " + true_description;
        } catch (Exception e) {
            e.printStackTrace();
            return "Ошибка при сохранении описания";
        }
    }

    public UrlResource getPhotoByDescription(String description) {
        try {
            String safeDescription = (description == null) ? "no_description"
                    : description.replaceAll("[^a-zA-Z0-9а-яА-ЯёЁ]", "_");
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(path, safeDescription + "_*")) {
                System.out.print("НАЗВАНИЕ ФАЙЛА:"+path);
                for (Path filePath : stream) {
                    return new UrlResource(filePath.toUri());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}