package com.example.demo.controller;


import com.example.demo.dto.SucursalDTO;
import com.example.demo.service.SucursalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/sucursal")
public class SucursalController {
    private SucursalService suc;

    public SucursalController(SucursalService suc) {
        this.suc = suc;
    }

    @PostMapping
    public ResponseEntity<SucursalDTO> create(@RequestBody SucursalDTO dto) {
        SucursalDTO created = suc.createSucursal(dto);
        return ResponseEntity.created(URI.create("/api/sucursale/" + created.getId()))
                .body(created);
    }


}
