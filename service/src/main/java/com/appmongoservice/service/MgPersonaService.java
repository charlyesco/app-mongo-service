package com.appmongoservice.service;

import java.util.List;
import com.appmongoservice.domain.MgPersona;

public interface MgPersonaService {

    MgPersona save(MgPersona mgPersona);

    List<MgPersona> findAll();

    MgPersona findById(String id);

    MgPersona findByIdPersona(Long idPersona);

    MgPersona update(String id, MgPersona mgPersona);

    void delete(String id);
}
