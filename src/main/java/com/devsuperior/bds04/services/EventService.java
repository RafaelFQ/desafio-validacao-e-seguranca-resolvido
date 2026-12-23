package com.devsuperior.bds04.services;


import com.devsuperior.bds04.dto.EventDTO;
import com.devsuperior.bds04.entities.City;
import com.devsuperior.bds04.entities.Event;
import com.devsuperior.bds04.repositories.CityRepository;
import com.devsuperior.bds04.repositories.EventRepository;
import com.devsuperior.bds04.services.exceptions.ResourceNotFoundException;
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

   @Transactional
   public EventDTO update(Long id, EventDTO dto) {

      Event entity = eventRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                  "Id not found: " + id));

      City city = cityRepository.findById(dto.getCityId())
            .orElseThrow(() -> new ResourceNotFoundException(
                  "City not found: " + dto.getCityId()));

      entity.setName(dto.getName());
      entity.setDate(dto.getDate());
      entity.setUrl(dto.getUrl());
      entity.setCity(city);

      entity = eventRepository.save(entity);

      return new EventDTO(entity);
   }
}

