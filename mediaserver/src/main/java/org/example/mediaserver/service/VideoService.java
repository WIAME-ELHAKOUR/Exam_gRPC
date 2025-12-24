package org.example.mediaserver.service;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.example.mediaserver.dao.VideoDao;
import org.example.mediaserver.entity.VideoEntity;
import org.example.mediaserver.mapper.VideoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.xproce.lab.*;

@GrpcService
public class VideoService extends VideoServiceGrpc.VideoServiceImplBase {

    @Autowired
    private VideoDao videoDao;

    @Autowired
    private VideoMapper videoMapper;

    @Override
    public void uploadVideo(UploadVideoRequest request, StreamObserver<Video> responseObserver) {
        VideoEntity videoEntity = videoMapper.fromUploadRequestToEntity(request);
        VideoEntity savedVideo = videoDao.save(videoEntity);
        Video video = videoMapper.fromEntityToProto(savedVideo);

        responseObserver.onNext(video);
        responseObserver.onCompleted();
    }

    @Override
    public void getVideo(VideoIdRequest request, StreamObserver<Video> responseObserver) {
        videoDao.findById(request.getId()).ifPresentOrElse(
                videoEntity -> {
                    Video video = videoMapper.fromEntityToProto(videoEntity);
                    responseObserver.onNext(video);
                    responseObserver.onCompleted();
                },
                () -> {
                    responseObserver.onError(new RuntimeException("Video not found with id: " + request.getId()));
                }
        );
    }
}