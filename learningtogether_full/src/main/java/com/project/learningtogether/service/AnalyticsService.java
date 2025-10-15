package com.project.learningtogether.service;

import com.project.learningtogether.entity.AnalyticsEvent;
import com.project.learningtogether.repository.AnalyticsRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AnalyticsService {
    private final AnalyticsRepository analyticsRepository;
    public AnalyticsService(AnalyticsRepository analyticsRepository){ this.analyticsRepository = analyticsRepository; }
    public AnalyticsEvent recordEvent(AnalyticsEvent e){ return analyticsRepository.save(e); }
    public List<AnalyticsEvent> listAll(){ return analyticsRepository.findAll(); }
}
