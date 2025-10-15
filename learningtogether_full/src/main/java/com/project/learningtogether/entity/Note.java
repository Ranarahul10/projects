package com.project.learningtogether.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "notes")
public class Note {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Lob private String content;
    private String filePath;
    private Boolean shared = false;
    private Instant createdAt = Instant.now();
    private Instant updatedAt;
    @Column(name = "created_by")
    private Long createdBy;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
    public String getContent(){return content;} public void setContent(String content){this.content=content;}
    public String getFilePath(){return filePath;} public void setFilePath(String filePath){this.filePath=filePath;}
    public Boolean getShared(){return shared;} public void setShared(Boolean shared){this.shared=shared;}
    public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant createdAt){this.createdAt=createdAt;}
    public Instant getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Instant updatedAt){this.updatedAt=updatedAt;}
    public Long getCreatedBy(){return createdBy;} public void setCreatedBy(Long createdBy){this.createdBy=createdBy;}
}
