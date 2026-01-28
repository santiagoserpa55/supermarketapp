package com.example.demo.controller;


import com.example.demo.dto.SucursalDTO;
import com.example.demo.service.SucursalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/sucursal")
public class SucursalController {
	
    private SucursalService suc;

    public SucursalController(SucursalService suc) {
        this.suc = suc;
    }
    
    @GetMapping
    public ResponseEntity<List<SucursalDTO>> getSucursals(){
    	return ResponseEntity.ok(suc.getSucursales());
    	
    }

    @PostMapping
    public ResponseEntity<SucursalDTO> create(@RequestBody SucursalDTO dto) {
        SucursalDTO created = suc.createSucursal(dto);
        return ResponseEntity.created(URI.create("/api/sucursale/" + created.getId()))
                .body(created);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<SucursalDTO> updateProduct(
    		@PathVariable("id") Long id,
    		@RequestBody SucursalDTO sucDto) {
    	return ResponseEntity.status(204).body(suc.updateSucursal(id, sucDto));
    	    	
    }


}
