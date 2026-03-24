package com.music.discovery.dto;

import lombok.Data;
import java.util.List;

@Data
public class DeezerChartResponse {
    private Tracks tracks;

    @Data
    public static class Tracks {
        private List<DeezerTrack> data;
    }
}