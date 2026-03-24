package com.music.discovery.domain;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Track {
    @Id
    private Long id;
    private String title;
    private Integer duration;
    private String preview;
    @ManyToOne
    @JoinColumn(name = "album_id")
    private Album album;
}