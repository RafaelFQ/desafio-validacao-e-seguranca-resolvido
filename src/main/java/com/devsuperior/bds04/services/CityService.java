package com.devsuperior.bds04.services;

import com.devsuperior.bds04.dto.CityDTO;
import com.devsuperior.bds04.entities.City;
import com.devsuperior.bds04.repositories.CityRepository;
import com.devsuperior.bds04.services.exceptions.DatabaseException;
import com.devsuperior.bds04.services.exceptions.ResourceNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CityService {

   private final CityRepository repository;

   public CityService(CityRepository repository) {
      this.repository = repository;
   }

   @Transactional(readOnly = true)
   public List<CityDTO> findAll() {

      List<City> cities = repository.findAllByOrderByNameAsc();

      return cities.stream()
            .map(city -> new CityDTO(city.getId(), city.getName()))
            .toList();
   }

   @Transactional
   public CityDTO insert(CityDTO dto) {
      City entity = new City(null, dto.getName());
      entity = repository.save(entity);
      return new CityDTO(entity.getId(), entity.getName());
   }

   @Transactional
   public void delete(Long id) {
      if (!repository.existsById(id)) {
         throw new ResourceNotFoundException("Id not found: " + id);
      } try {
         repository.deleteById(id);
         repository.flush();
      } catch (DataIntegrityViolationException e) {
         throw new DatabaseException("Referential integrity failure");
      }
   }
}
