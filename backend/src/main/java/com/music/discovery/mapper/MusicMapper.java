package com.music.discovery.mapper;

import com.music.discovery.domain.*;
import com.music.discovery.dto.*;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MusicMapper {

    Artist toArtist(DeezerArtist deezerArtist);
    Album toAlbum(DeezerAlbum deezerAlbum);
    Track toTrack(DeezerTrack deezerTrack);
}