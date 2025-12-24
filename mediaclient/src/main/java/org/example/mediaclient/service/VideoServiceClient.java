package org.example.mediaclient.service;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.example.mediaclient.dto.VideoDto;
import org.example.mediaclient.mapper.VideoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xproce.lab.*;

@Service
public class VideoServiceClient {

    @GrpcClient("mediaserver")
    VideoServiceGrpc.VideoServiceBlockingStub stub;

    @Autowired
    private VideoMapper mapper;

    public VideoDto uploadVideo(UploadVideoRequest videoRequest) {
        Video video = stub.uploadVideo(videoRequest);
        VideoDto videoDto = mapper.fromVideoProtoToVideoDto(video);
        return videoDto;
    }

    public VideoDto getVideo(String videoId) {
        VideoIdRequest request = VideoIdRequest.newBuilder()
                .setId(videoId)
                .build();
        Video video = stub.getVideo(request);
        return mapper.fromVideoProtoToVideoDto(video);
    }
}