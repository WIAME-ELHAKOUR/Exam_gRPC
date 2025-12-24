package org.example.mediaclient.mapper;

import org.example.mediaclient.dto.CreatorDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import org.xproce.lab.Creator;

@Component
public class CreatorMapper {
    private final ModelMapper modelMapper;

    public CreatorMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public CreatorDto fromProtoToDto(Creator creator) {
        CreatorDto creatorDto = new CreatorDto();
        creatorDto.setId(creator.getId());
        creatorDto.setName(creator.getName());
        creatorDto.setEmail(creator.getEmail());
        return creatorDto;
    }

    public Creator fromDtoToProto(CreatorDto dto) {
        return Creator.newBuilder()
                .setId(dto.getId())
                .setName(dto.getName())
                .setEmail(dto.getEmail())
                .build();
    }
}