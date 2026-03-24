package com.music.discovery.domain;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Album {
    @Id
    private Long id;
    private String title;
    private String cover;
    private String coverSmall;
    private String coverMedium;
    private String coverBig;
    private String coverXl;
    @ManyToOne
    @JoinColumn(name = "artist_id")
    private Artist artist;
}