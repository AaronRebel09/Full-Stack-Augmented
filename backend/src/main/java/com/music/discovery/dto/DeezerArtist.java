package com.music.discovery.dto;

import lombok.Data;

@Data
public class DeezerArtist {
    private Long id;
    private String name;
    private String picture;
    private String pictureSmall;
    private String pictureMedium;
    private String pictureBig;
    private String pictureXl;
}