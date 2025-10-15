package com.project.learningtogether.controller;

import com.project.learningtogether.entity.AnalyticsEvent;
import com.project.learningtogether.service.AnalyticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {
    private final AnalyticsService analyticsService;
    public AnalyticsController(AnalyticsService analyticsService){ this.analyticsService = analyticsService; }
    @PostMapping("/event") public ResponseEntity<?> record(@RequestBody AnalyticsEvent e){ return ResponseEntity.ok(analyticsService.recordEvent(e)); }
    @GetMapping("/events") public ResponseEntity<List<AnalyticsEvent>> events(){ return ResponseEntity.ok(analyticsService.listAll()); }
}
