package com.project.learningtogether.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "analytics_event")
public class AnalyticsEvent {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "user_id")
    private Long userId;
    private String eventType;
    @Lob private String payload;
    private Instant createdAt = Instant.now();
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getUserId(){return userId;} public void setUserId(Long userId){this.userId=userId;}
    public String getEventType(){return eventType;} public void setEventType(String eventType){this.eventType=eventType;}
    public String getPayload(){return payload;} public void setPayload(String payload){this.payload=payload;}
    public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant createdAt){this.createdAt=createdAt;}
}
