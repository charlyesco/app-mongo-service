package com.appmongoservice.api;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import io.swagger.annotations.ApiOperation;

import com.appmongoservice.api.dto.request.MgPersonaRequestDTO;
import com.appmongoservice.api.dto.response.MgPersonaResponseDTO;

@RequestMapping(value = "/personas")
public interface MgPersonaController {

    @ApiOperation(value = "Get all personas")
    @GetMapping
    List<MgPersonaResponseDTO> findAll();

    @ApiOperation(value = "Get persona by id")
    @GetMapping("/{id}")
    MgPersonaResponseDTO findById(@PathVariable("id") String id);

    @ApiOperation(value = "Create persona")
    @PostMapping
    MgPersonaResponseDTO create(@RequestBody MgPersonaRequestDTO request);

    @ApiOperation(value = "Update persona")
    @PutMapping("/{id}")
    MgPersonaResponseDTO update(@PathVariable("id") String id, @RequestBody MgPersonaRequestDTO request);

    @ApiOperation(value = "Delete persona")
    @DeleteMapping("/{id}")
    void delete(@PathVariable("id") String id);
}
