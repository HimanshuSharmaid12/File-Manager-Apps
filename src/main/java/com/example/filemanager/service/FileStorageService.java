 package com.example.filemanager.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.filemanager.entity.FileEntity;
import com.example.filemanager.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;

@Service
public class FileStorageService {

    @Autowired
    private Cloudinary cloudinary;

    @Autowired
    private FileRepository fileRepo;

    public FileEntity storeFile(MultipartFile file) throws IOException {
        Map uploadResult = cloudinary.uploader().upload(file.getBytes(),
                ObjectUtils.asMap("resource_type", "auto"));

        FileEntity fileEntity = new FileEntity();
        fileEntity.setFileName((String) uploadResult.get("original_filename"));
        fileEntity.setFileType(file.getContentType());
        fileEntity.setFilePath((String) uploadResult.get("secure_url")); // cloud URL
        fileEntity.setPublicId((String) uploadResult.get("public_id"));  // needed for delete

        return fileRepo.save(fileEntity);
    }

    public List<FileEntity> getAllFiles() {
        return fileRepo.findAll();
    }

    public Optional<FileEntity> getFile(Long id) {
        return fileRepo.findById(id);
    }

    public void deleteFile(Long id) throws IOException {
        FileEntity file = fileRepo.findById(id).orElseThrow();

        // delete from Cloudinary
        cloudinary.uploader().destroy(file.getPublicId(),
                ObjectUtils.asMap("resource_type", "auto"));

        // delete from DB
        fileRepo.delete(file);
    }
}
