package org.example.mediaserver.mapper;

import org.example.mediaserver.entity.CreatorEntity;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import org.xproce.lab.Creator;

@Component
public class CreatorMapper {
    private final ModelMapper modelMapper;

    public CreatorMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public CreatorEntity fromProtoToEntity(Creator proto) {
        return new CreatorEntity(
                proto.getId(),
                proto.getName(),
                proto.getEmail()
        );
    }

    public Creator fromEntityToProto(CreatorEntity entity) {
        return Creator.newBuilder()
                .setId(entity.getId())
                .setName(entity.getName())
                .setEmail(entity.getEmail())
                .build();
    }
}