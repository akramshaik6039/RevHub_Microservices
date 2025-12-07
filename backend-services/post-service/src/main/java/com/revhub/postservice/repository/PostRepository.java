package com.revhub.postservice.repository;

import com.revhub.postservice.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    Integer countByAuthorId(Long authorId);
}