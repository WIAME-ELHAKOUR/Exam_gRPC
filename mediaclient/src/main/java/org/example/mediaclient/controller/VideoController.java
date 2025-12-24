package org.example.mediaclient.controller;

import org.example.mediaclient.dto.UploadVideoRequestDto;
import org.example.mediaclient.dto.VideoDto;
import org.example.mediaclient.service.VideoServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.xproce.lab.Creator;
import org.xproce.lab.UploadVideoRequest;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    @Autowired
    private VideoServiceClient videoService;

    @PostMapping("/upload")
    public VideoDto uploadVideo(@RequestBody UploadVideoRequestDto requestDto) {
        Creator creator = Creator.newBuilder()
                .setId(requestDto.getCreator().getId())
                .setName(requestDto.getCreator().getName())
                .setEmail(requestDto.getCreator().getEmail())
                .build();

        UploadVideoRequest request = UploadVideoRequest.newBuilder()
                .setTitle(requestDto.getTitle())
                .setDescription(requestDto.getDescription())
                .setUrl(requestDto.getUrl())
                .setDurationSeconds(requestDto.getDurationSeconds())
                .setCreator(creator)
                .build();

        VideoDto videoDto = videoService.uploadVideo(request);
        System.out.println("Video uploaded: " + videoDto);
        return videoDto;
    }

    @GetMapping("/test")
    public VideoDto testUploadVideo() {
        Creator creator = Creator.newBuilder()
                .setName("Xproce")
                .setEmail("hirchoua.badr@gmail.com")
                .setId("2")
                .build();

        UploadVideoRequest request = UploadVideoRequest.newBuilder()
                .setTitle("grpc 101")
                .setDescription("The gRPC 101 is an introductory course to master Grpc")
                .setUrl("https://github.com/badrhr/gRPC101")
                .setDurationSeconds(380)
                .setCreator(creator)
                .build();

        VideoDto videoDto = videoService.uploadVideo(request);
        System.out.println(videoDto);
        return videoDto;
    }

    @GetMapping("/{id}")
    public VideoDto getVideo(@PathVariable String id) {
        return videoService.getVideo(id);
    }
}