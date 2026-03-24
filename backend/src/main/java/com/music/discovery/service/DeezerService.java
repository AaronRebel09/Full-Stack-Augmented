package com.music.discovery.service;

import com.music.discovery.domain.*;
import com.music.discovery.dto.DeezerChartResponse;
import com.music.discovery.mapper.MusicMapper;
import com.music.discovery.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DeezerService {

    private final WebClient webClient = WebClient.builder().baseUrl("https://api.deezer.com").build();
    private final MusicMapper mapper;
    private final ArtistRepository artistRepository;
    private final AlbumRepository albumRepository;
    private final TrackRepository trackRepository;
    private final TrendingChartRepository trendingChartRepository;

    public Mono<Void> fetchAndSaveChart() {
        return webClient.get()
                .uri("/chart")
                .retrieve()
                .bodyToMono(DeezerChartResponse.class)
                .doOnNext(response -> {
                    LocalDateTime now = LocalDateTime.now();
                    List<DeezerChartResponse.Tracks> tracks = List.of(response.getTracks()); // assuming it's List<DeezerTrack>
                    // Wait, response.getTracks() is Tracks, which has data List<DeezerTrack>
                    List<com.music.discovery.dto.DeezerTrack> deezerTracks = response.getTracks().getData();
                    for (int i = 0; i < deezerTracks.size(); i++) {
                        com.music.discovery.dto.DeezerTrack dt = deezerTracks.get(i);
                        Artist artist = mapper.toArtist(dt.getArtist());
                        artistRepository.save(artist);
                        Album album = mapper.toAlbum(dt.getAlbum());
                        album.setArtist(artist);
                        albumRepository.save(album);
                        Track track = mapper.toTrack(dt);
                        track.setAlbum(album);
                        trackRepository.save(track);
                        TrendingChart chart = new TrendingChart();
                        chart.setTrack(track);
                        chart.setPosition(i + 1);
                        chart.setFetchedAt(now);
                        trendingChartRepository.save(chart);
                    }
                })
                .then();
    }
}