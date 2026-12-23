package com.devsuperior.bds04.controllers;

import com.devsuperior.bds04.dto.CityDTO;
import com.devsuperior.bds04.services.CityService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/cities")
public class CityController {

   private final CityService service;

   public CityController(CityService service) {
      this.service = service;
   }

   @GetMapping
   public List<CityDTO> findAll() {
      return service.findAll();
   }

   @PreAuthorize("hasRole('ROLE_ADMIN')")
   @PostMapping
   public ResponseEntity<CityDTO> insert(@Valid @RequestBody CityDTO dto) {
      CityDTO newDto = service.insert(dto);
      return ResponseEntity.status(HttpStatus.CREATED).body(newDto);
   }

   @DeleteMapping(value = "/{id}")
   public ResponseEntity<Void> delete(@PathVariable Long id) {
      service.delete(id);
      return ResponseEntity.noContent().build();
   }
}
