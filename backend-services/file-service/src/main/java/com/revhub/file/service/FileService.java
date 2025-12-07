package com.revhub.file.service;

import com.revhub.file.entity.FileMetadata;
import com.revhub.file.repository.FileMetadataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileService {
    
    @Autowired
    private FileMetadataRepository fileMetadataRepository;
    
    @Value("${app.file.upload-dir:uploads}")
    private String uploadDir;

    public FileMetadata uploadFile(MultipartFile file, String uploadedBy) throws IOException {
        String fileId = UUID.randomUUID().toString();
        String fileName = fileId + "_" + file.getOriginalFilename();
        
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath);
        
        FileMetadata metadata = new FileMetadata(
            fileId,
            file.getOriginalFilename(),
            fileName,
            filePath.toString(),
            file.getContentType(),
            file.getSize(),
            uploadedBy
        );
        
        return fileMetadataRepository.save(metadata);
    }

    public Resource downloadFile(String fileId) throws IOException {
        FileMetadata metadata = fileMetadataRepository.findByFileId(fileId)
            .orElseThrow(() -> new RuntimeException("File not found"));
        
        Path filePath = Paths.get(metadata.getFilePath());
        Resource resource = new UrlResource(filePath.toUri());
        
        if (resource.exists() && resource.isReadable()) {
            return resource;
        } else {
            throw new RuntimeException("File not found or not readable");
        }
    }

    public FileMetadata getFileMetadata(String fileId) {
        return fileMetadataRepository.findByFileId(fileId)
            .orElseThrow(() -> new RuntimeException("File not found"));
    }

    public void deleteFile(String fileId) throws IOException {
        FileMetadata metadata = getFileMetadata(fileId);
        Path filePath = Paths.get(metadata.getFilePath());
        Files.deleteIfExists(filePath);
        fileMetadataRepository.delete(metadata);
    }
}