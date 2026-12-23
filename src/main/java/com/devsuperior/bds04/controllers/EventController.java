package com.devsuperior.bds04.controllers;

import com.devsuperior.bds04.dto.EventDTO;
import com.devsuperior.bds04.services.EventService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/events")
public class EventController {

   private final EventService service;

   public EventController(EventService service) {
      this.service = service;
   }

   @PutMapping(value = "/{id}")
   public ResponseEntity<EventDTO> update(
         @PathVariable Long id,
         @RequestBody EventDTO dto) {

      EventDTO updatedDto = service.update(id, dto);

      return ResponseEntity.ok(updatedDto);
   }
}

