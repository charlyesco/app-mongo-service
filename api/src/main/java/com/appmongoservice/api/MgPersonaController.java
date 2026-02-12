package com.appmongoservice.api;

import java.util.List;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.appmongoservice.api.dto.request.MgPersonaRequestDTO;
import com.appmongoservice.api.dto.response.MgPersonaResponseDTO;

@Tag(name = "MgPersonaController")
@RestController
@RequestMapping("/personas")
public interface MgPersonaController {

    @GetMapping
    List<MgPersonaResponseDTO> findAll();

    @GetMapping("/{id}")
    MgPersonaResponseDTO findById(@PathVariable("id") String id);

    @PostMapping
    MgPersonaResponseDTO create(@RequestBody MgPersonaRequestDTO request);

    @PutMapping("/{id}")
    MgPersonaResponseDTO update(@PathVariable("id") String id, @RequestBody MgPersonaRequestDTO request);

    @DeleteMapping("/{id}")
    void delete(@PathVariable("id") String id);
}
