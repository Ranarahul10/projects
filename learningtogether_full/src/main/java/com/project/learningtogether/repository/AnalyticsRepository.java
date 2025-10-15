package com.project.learningtogether.repository;

import com.project.learningtogether.entity.AnalyticsEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnalyticsRepository extends JpaRepository<AnalyticsEvent, Long> {
}
