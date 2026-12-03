package br.com.farmmanagement.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import java.time.LocalDate;


import br.com.farmmanagement.enums.MatingType;
import br.com.farmmanagement.model.BreedingEvent;
import br.com.farmmanagement.repository.BreedingEventRepository;

public class BreedingEventServiceTest {
    
    @Mock 
    private BreedingEventRepository repository;

    private BreedingEvent breedingEvent;
    
    private BreedingEventService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        service = new BreedingEventService(repository);

        breedingEvent = new BreedingEvent(
            null, 
            2L, 
            4L, 
            MatingType.INSEMINATION, 
            LocalDate.of(2026, 3, 4));

    }

    @Test 
    void shouldSaveBreedingEvent() {

        when(repository.save(breedingEvent)).thenReturn(breedingEvent);

        BreedingEvent saved = service.save(breedingEvent);

        assertEquals(breedingEvent, saved);

        verify(repository).save(breedingEvent);
    }

    @Test
    void shouldFindBreedingEventById() {
        Long id = 1L;

        when(repository.findById(id)).thenReturn(Optional.of(breedingEvent));

        Optional<BreedingEvent> result = service.findById(id);

        assertTrue(result.isPresent());

        verify(repository).findById(id);

    }

    @Test 
    void shouldFindAllBreedingEvents() {
        
        List<BreedingEvent> breedingEvents = List.of(breedingEvent);

        when(repository.findAll()).thenReturn(breedingEvents);

        List<BreedingEvent> result = service.findAll();

        assertEquals(breedingEvents, result);
        verify(repository).findAll();
    }

    @Test
    void shouldUpdateBreedingEvent() {
        Long id = 10L;

        BreedingEvent event = new BreedingEvent(id, 5L, 6L, MatingType.NATURAL_COVER, LocalDate.of(2026, 5, 2)
        );

        when(repository.save(event))
        .thenReturn(event);

        when(repository.findById(id)).thenReturn(Optional.of(event));

        BreedingEvent result = service.update(id, event);

        assertEquals(event.getFemaleBreedingAnimalId(), result.getFemaleBreedingAnimalId());

        assertEquals(id, result.getId());

        assertEquals(event.getMaleBreedingAnimalId(),
             result.getMaleBreedingAnimalId());

        assertEquals(event.getMatingType(),
             result.getMatingType());

        assertEquals(event.getBreedingDate(),
             result.getBreedingDate());

        verify(repository).findById(id);

        verify(repository).save(event);

    }

    @Test
    void shouldNotUpdateBreedingEventWithInexistentId() {
        Long id = 999L;

// Mockito
      when (repository.findById(id)).thenReturn(Optional.empty());

// JUnit 5
        assertThrows(IllegalArgumentException.class, () -> {
            service.update(id, breedingEvent);
        });

// Mockito
        verify(repository).findById(id);

        verify(repository, never()).save(any());

    }

    @Test 
    void shouldDeleteById(){
        
        Long id = 1L;

        service.deleteById(id);

        verify(repository).deleteById(id);
        
    }

   

}
