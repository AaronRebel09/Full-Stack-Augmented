package com.music.discovery.repository;

import com.music.discovery.domain.TrendingChart;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TrendingChartRepository extends JpaRepository<TrendingChart, Long> {
    List<TrendingChart> findByFetchedAtOrderByPositionAsc(java.time.LocalDateTime fetchedAt);
}