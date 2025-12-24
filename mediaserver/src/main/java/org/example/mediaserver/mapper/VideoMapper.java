package org.example.mediaserver.mapper;

import org.example.mediaserver.entity.VideoEntity;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import org.xproce.lab.UploadVideoRequest;
import org.xproce.lab.Video;

@Component
public class VideoMapper {
    private final ModelMapper modelMapper;
    private final CreatorMapper creatorMapper;

    public VideoMapper(ModelMapper modelMapper, CreatorMapper creatorMapper) {
        this.modelMapper = modelMapper;
        this.creatorMapper = creatorMapper;
    }

    public VideoEntity fromUploadRequestToEntity(UploadVideoRequest request) {
        VideoEntity entity = new VideoEntity();
        entity.setTitle(request.getTitle());
        entity.setDescription(request.getDescription());
        entity.setUrl(request.getUrl());
        entity.setDurationSeconds(request.getDurationSeconds());
        entity.setCreator(creatorMapper.fromProtoToEntity(request.getCreator()));
        return entity;
    }

    public Video fromEntityToProto(VideoEntity entity) {
        return Video.newBuilder()
                .setId(entity.getId())
                .setTitle(entity.getTitle())
                .setDescription(entity.getDescription())
                .setUrl(entity.getUrl())
                .setDurationSeconds(entity.getDurationSeconds())
                .setCreator(creatorMapper.fromEntityToProto(entity.getCreator()))
                .build();
    }
}