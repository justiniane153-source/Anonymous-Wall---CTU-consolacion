package com.system.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "posts")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "display_mode", nullable = false)
    private String displayMode = "ANONYMOUS";

    @Column(name = "author_alias")
    private String authorAlias;

    private String category;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private boolean approved = false; // Default to false until admin approves

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.displayMode == null || this.displayMode.trim().isEmpty()) {
            this.displayMode = "ANONYMOUS";
        }
        if (this.authorAlias == null || this.authorAlias.trim().isEmpty()) {
            this.authorAlias = "Anonymous Scholar";
        }
        if (this.category == null || this.category.trim().isEmpty()) {
            this.category = "Academics";
        }
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getDisplayMode() { return displayMode; }
    public void setDisplayMode(String displayMode) { this.displayMode = displayMode; }

    public String getAuthorAlias() { return authorAlias; }
    public void setAuthorAlias(String authorAlias) { this.authorAlias = authorAlias; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }
}