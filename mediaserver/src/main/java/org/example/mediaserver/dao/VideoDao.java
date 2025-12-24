package org.example.mediaserver.dao;

import org.example.mediaserver.entity.VideoEntity;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class VideoDao {
    private Map<String, VideoEntity> videos = new HashMap<>();

    public VideoEntity save(VideoEntity video) {
        video.setId(UUID.randomUUID().toString());
        videos.put(video.getId(), video);
        return video;
    }

    public Optional<VideoEntity> findById(String id) {
        return Optional.ofNullable(videos.get(id));
    }

    public List<VideoEntity> findAll() {
        return new ArrayList<>(videos.values());
    }

    public List<VideoEntity> findByCreatorId(String creatorId) {
        return videos.values().stream()
                .filter(video -> video.getCreator() != null && 
                        video.getCreator().getId().equals(creatorId))
                .collect(Collectors.toList());
    }
}
