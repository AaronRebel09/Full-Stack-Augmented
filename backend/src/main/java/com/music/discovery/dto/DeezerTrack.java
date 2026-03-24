package com.music.discovery.dto;

import lombok.Data;

@Data
public class DeezerTrack {
    private Long id;
    private String title;
    private Integer duration;
    private String preview;
    private DeezerArtist artist;
    private DeezerAlbum album;
}