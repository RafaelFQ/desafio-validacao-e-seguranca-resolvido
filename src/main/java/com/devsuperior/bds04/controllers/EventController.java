package com.devsuperior.bds04.controllers;

import com.devsuperior.bds04.dto.EventDTO;
import com.devsuperior.bds04.services.EventService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/events")
public class EventController {

   private final EventService service;

   public EventController(EventService service) {
      this.service = service;
   }

   @GetMapping
   public ResponseEntity<Page<EventDTO>> findAll(Pageable pageable) {
      Page<EventDTO> list = service.findAllPaged(pageable);
      return ResponseEntity.ok(list);
   }

   @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_CLIENT')")
   @PostMapping
   public ResponseEntity<EventDTO> insert(@Valid @RequestBody EventDTO dto) {
      dto = service.insert(dto);
      URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
            .buildAndExpand(dto.getId()).toUri();
      return ResponseEntity.created(uri).body(dto);
   }

   @PutMapping(value = "/{id}")
   public ResponseEntity<EventDTO> update(
         @PathVariable Long id,
         @RequestBody EventDTO dto) {

      EventDTO updatedDto = service.update(id, dto);

      return ResponseEntity.ok(updatedDto);
   }
}


