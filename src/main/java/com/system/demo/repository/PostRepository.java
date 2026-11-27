package com.system.demo.repository;

import com.system.demo.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByApprovedTrue();
    List<Post> findByApprovedFalse();
}