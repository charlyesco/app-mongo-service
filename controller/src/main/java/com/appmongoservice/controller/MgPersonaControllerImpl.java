package com.appmongoservice.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

import com.appmongoservice.controller.mapper.MgPersonaMapper;
import com.appmongoservice.api.dto.request.MgPersonaRequestDTO;
import com.appmongoservice.domain.MgPersona;
import com.appmongoservice.api.dto.response.MgPersonaResponseDTO;
import com.appmongoservice.api.MgPersonaController;
import com.appmongoservice.service.MgPersonaService;

@RestController
public class MgPersonaControllerImpl implements MgPersonaController {

    @Autowired
    private MgPersonaService mgPersonaService;

    @Autowired
    private MgPersonaMapper mgPersonaMapper;

    @Override
    public List<MgPersonaResponseDTO> findAll() {
        return mgPersonaMapper.toMgPersonaResponseDTOList(mgPersonaService.findAll());
    }

    @Override
    public MgPersonaResponseDTO findByIdPersona(@PathVariable("idPersona") Long idPersona) {
        return mgPersonaMapper.toMgPersonaResponseDTO(mgPersonaService.findByIdPersona(idPersona));
    }

    @Override
    public MgPersonaResponseDTO create(@RequestBody MgPersonaRequestDTO request) {
        MgPersona result = mgPersonaService.save(mgPersonaMapper.toMgPersona(request));
        return mgPersonaMapper.toMgPersonaResponseDTO(result);
    }

    @Override
    public MgPersonaResponseDTO update(@PathVariable("id") String id, @RequestBody MgPersonaRequestDTO request) {
        MgPersona result = mgPersonaService.update(id, mgPersonaMapper.toMgPersona(request));
        return mgPersonaMapper.toMgPersonaResponseDTO(result);
    }

    @Override
    public void delete(@PathVariable("id") String id) {
        mgPersonaService.delete(id);
    }
}
