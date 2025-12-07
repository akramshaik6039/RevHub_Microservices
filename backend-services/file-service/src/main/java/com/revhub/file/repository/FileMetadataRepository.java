package com.revhub.file.repository;

import com.revhub.file.entity.FileMetadata;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface FileMetadataRepository extends JpaRepository<FileMetadata, Long> {
    Optional<FileMetadata> findByFileId(String fileId);
    List<FileMetadata> findByUploadedByOrderByUploadedAtDesc(String uploadedBy);
}