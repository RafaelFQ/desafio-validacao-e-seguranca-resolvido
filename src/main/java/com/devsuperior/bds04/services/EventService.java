package com.devsuperior.bds04.services;

import com.devsuperior.bds04.dto.EventDTO;
import com.devsuperior.bds04.entities.City;
import com.devsuperior.bds04.entities.Event;
import com.devsuperior.bds04.repositories.CityRepository;
import com.devsuperior.bds04.repositories.EventRepository;
import com.devsuperior.bds04.services.exceptions.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EventService {

   private final EventRepository eventRepository;
   private final CityRepository cityRepository;

   public EventService(
         EventRepository eventRepository,
         CityRepository cityRepository) {
      this.eventRepository = eventRepository;
      this.cityRepository = cityRepository;
   }

   @Transactional(readOnly = true)
   public Page<EventDTO> findAllPaged(Pageable pageable) {
      Page<Event> page = eventRepository.findAll(pageable);
      return page.map(EventDTO::new);
   }

   @Transactional
   public EventDTO insert(EventDTO dto) {
      Event entity = new Event();
      copyDtoToEntity(dto, entity);
      entity = eventRepository.save(entity);
      return new EventDTO(entity);
   }

   @Transactional
   public EventDTO update(Long id, EventDTO dto) {
      Event entity = eventRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                  "Id not found: " + id));

      copyDtoToEntity(dto, entity);
      entity = eventRepository.save(entity);

      return new EventDTO(entity);
   }

   private void copyDtoToEntity(EventDTO dto, Event entity) {
      City city = cityRepository.findById(dto.getCityId())
            .orElseThrow(() -> new ResourceNotFoundException(
                  "City not found: " + dto.getCityId()));

      entity.setName(dto.getName());
      entity.setDate(dto.getDate());
      entity.setUrl(dto.getUrl());
      entity.setCity(city);
   }
}

