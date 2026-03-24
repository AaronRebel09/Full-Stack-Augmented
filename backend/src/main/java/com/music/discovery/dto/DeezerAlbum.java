package com.music.discovery.dto;

import lombok.Data;

@Data
public class DeezerAlbum {
    private Long id;
    private String title;
    private String cover;
    private String coverSmall;
    private String coverMedium;
    private String coverBig;
    private String coverXl;
}