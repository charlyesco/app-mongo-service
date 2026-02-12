package com.appmongoservice.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.appmongoservice.service.MgPersonaService;
import com.appmongoservice.domain.MgPersona;
import com.appmongoservice.domain.repository.MgPersonaRepository;

@Service
public class MgPersonaServiceImpl implements MgPersonaService {

    @Autowired
    private MgPersonaRepository mgPersonaRepository;

    @Override
    public MgPersona save(MgPersona mgPersona) {
        return mgPersonaRepository.save(mgPersona);
    }

    @Override
    public List<MgPersona> findAll() {
        return mgPersonaRepository.findAll();
    }

    @Override
    public MgPersona findById(String id) {
        return mgPersonaRepository.findById(id).orElse(null);
    }

    @Override
    public MgPersona update(String id, MgPersona mgPersona) {
        mgPersona.setId(id);
        return mgPersonaRepository.save(mgPersona);
    }

    @Override
    public void delete(String id) {
        mgPersonaRepository.deleteById(id);
    }

    @Override
    public MgPersona findByIdPersona(Long idPersona) {
        return mgPersonaRepository.findByIdPersona(idPersona);
    }
}
