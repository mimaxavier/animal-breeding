package br.com.farmmanagement.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.cglib.core.Local;

import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.any;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.com.farmmanagement.model.PregnancyDiagnosis;
import br.com.farmmanagement.enums.StatusPregnancy;

import br.com.farmmanagement.repository.PregnancyDiagnosisRepository;

public class PregnancyDiagnosisServiceTest {

    @Mock 

    private PregnancyDiagnosisRepository repository;

    private PregnancyDiagnosisService service;

    private PregnancyDiagnosis pregnancyDiagnosis;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        service = new PregnancyDiagnosisService(repository);

        pregnancyDiagnosis = new PregnancyDiagnosis(
            null,
            2L, 
            StatusPregnancy.CONFIRMED, 
            LocalDate.of(2025, 4, 1));
    }

    @Test 
    void shouldSavePregnancyDiagnosis() {
        when(repository.save(pregnancyDiagnosis)).thenReturn(pregnancyDiagnosis);

        PregnancyDiagnosis saved = service.save(pregnancyDiagnosis);

        assertEquals(pregnancyDiagnosis, saved);

        verify(repository).save(pregnancyDiagnosis);

    }

    @Test
    void shouldFindPregnancyDiagnosisById() {
        Long id = 1L;

        when(repository.findById(id)).thenReturn(Optional.of(pregnancyDiagnosis));

        Optional<PregnancyDiagnosis> result = service.findById(id);

        assertTrue(result.isPresent());

        verify(repository).findById(id);
    }

    @Test
    void shouldFindAllPregnancyDiagnosis() {
        List<PregnancyDiagnosis> pregnancyDiagnosises = List.of(pregnancyDiagnosis);

        when(repository.findAll()).thenReturn(pregnancyDiagnosises);

        List<PregnancyDiagnosis> result = service.findAll();

        assertEquals(pregnancyDiagnosises, result);
        verify(repository).findAll();

    }

    @Test
    void shouldDeleteById() {
        Long id = 1L;

        service.deleteById(id);

        verify(repository).deleteById(id);
    }

    @Test void shouldReturnEmptyWhenPregnancyDiagnosisNotFound() {
        Long id = 10L;

        when(repository.findById(id)).thenReturn(Optional.empty());

        Optional<PregnancyDiagnosis> result = service.findById(id);

        assertTrue(result.isEmpty());

        verify(repository).findById(id);
        
    
    }

    @Test
    void shouldUpdatePregnancyDiagnosis() {
        Long id = 10L;

        PregnancyDiagnosis diagnosis = new PregnancyDiagnosis(id, 5L, StatusPregnancy.LOST, LocalDate.of(2025, 2, 1)
        );

        when(repository.save(diagnosis))
        .thenReturn(diagnosis);

        when(repository.findById(id)).thenReturn(Optional.of(diagnosis));

        PregnancyDiagnosis result = service.update(id, pregnancyDiagnosis);

        assertEquals(pregnancyDiagnosis.getStatusPregnancy(), result.getStatusPregnancy());

        assertEquals(id, result.getId());

        assertEquals(pregnancyDiagnosis.getBreedingEventId(),
             result.getBreedingEventId());

        assertEquals(pregnancyDiagnosis.getStatusPregnancy(),
             result.getStatusPregnancy());

        assertEquals(pregnancyDiagnosis.getDiagnosisDate(),
             result.getDiagnosisDate());

        verify(repository).findById(id);

        verify(repository).save(diagnosis);


    }

    @Test
    void shouldNotUpdatePregnancyDiagnosisWithInexistentId() {
        Long id = 999L;

// Mockito
      when (repository.findById(id)).thenReturn(Optional.empty());

// JUnit 5
        assertThrows(IllegalArgumentException.class, () -> {
            service.update(id, pregnancyDiagnosis);
        });

// Mockito
        verify(repository).findById(id);

        verify(repository, never()).save(any());

    }

} 
