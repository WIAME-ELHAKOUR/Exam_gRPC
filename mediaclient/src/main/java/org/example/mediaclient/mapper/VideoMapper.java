package org.example.mediaclient.mapper;

import org.example.mediaclient.dto.VideoDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import org.xproce.lab.Video;

@Component
public class VideoMapper {
    private final ModelMapper modelMapper;
    private final CreatorMapper creatorMapper;

    public VideoMapper(ModelMapper modelMapper, CreatorMapper creatorMapper) {
        this.modelMapper = modelMapper;
        this.creatorMapper = creatorMapper;
    }

    public VideoDto fromVideoProtoToVideoDto(Video video) {
        VideoDto videoDto = new VideoDto();
        videoDto.setId(video.getId());
        videoDto.setTitle(video.getTitle());
        videoDto.setDescription(video.getDescription());
        videoDto.setUrl(video.getUrl());
        videoDto.setDurationSeconds(video.getDurationSeconds());
        videoDto.setCreator(creatorMapper.fromProtoToDto(video.getCreator()));
        return videoDto;
    }
}