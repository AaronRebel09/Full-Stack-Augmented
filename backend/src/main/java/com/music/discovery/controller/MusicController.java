package com.music.discovery.controller;

import com.music.discovery.domain.TrendingChart;
import com.music.discovery.repository.TrendingChartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/music")
@RequiredArgsConstructor
public class MusicController {

    private final TrendingChartRepository trendingChartRepository;
    private final com.music.discovery.service.DeezerService deezerService;

    @GetMapping("/top10")
    public List<TrendingChart> getTop10() {
        // Get the latest fetched
        LocalDateTime latest = trendingChartRepository.findAll().stream()
                .map(TrendingChart::getFetchedAt)
                .max(LocalDateTime::compareTo)
                .orElse(LocalDateTime.now());
        return trendingChartRepository.findByFetchedAtOrderByPositionAsc(latest);
    }

    @PostMapping("/fetch")
    public Mono<Void> fetchChart() {
        return deezerService.fetchAndSaveChart();
    }
}