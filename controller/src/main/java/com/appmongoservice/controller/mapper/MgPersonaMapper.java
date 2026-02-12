package com.appmongoservice.controller.mapper;

import java.util.List;
import org.mapstruct.Mapper;

import com.appmongoservice.domain.MgPersona;
import com.appmongoservice.api.dto.request.MgPersonaRequestDTO;
import com.appmongoservice.api.dto.response.MgPersonaResponseDTO;

@Mapper(componentModel = "spring")
public interface MgPersonaMapper {

    MgPersonaResponseDTO toMgPersonaResponseDTO(MgPersona mgPersona);

    @org.mapstruct.Mapping(target = "id", ignore = true)
    MgPersona toMgPersona(MgPersonaRequestDTO request);

    List<MgPersonaResponseDTO> toMgPersonaResponseDTOList(List<MgPersona> mgPersonas);
}
