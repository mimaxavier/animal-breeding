package br.com.farmmanagement.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import br.com.farmmanagement.enums.BreedingRole;
import br.com.farmmanagement.enums.BreedingStatus;
import br.com.farmmanagement.model.BreedingAnimal;
import br.com.farmmanagement.repository.BreedingAnimalRepository;

public class BreedingAnimalServiceTest {

    private BreedingAnimalService service;

    @BeforeEach
    void setUp() {
            MockitoAnnotations.openMocks(this);

            service = new BreedingAnimalService(repository);

            breedingAnimal = new BreedingAnimal(
            null, 
            4L, 
            BreedingRole.MALE, 
            BreedingStatus.INAVAILABLE_FOR_BREEDING);
    }

    @Mock
    private BreedingAnimalRepository repository;

    private BreedingAnimal breedingAnimal;

    @Test
    void shouldSaveAnimalBreeding() {

        when(repository.save(breedingAnimal)).thenReturn(breedingAnimal);

        BreedingAnimal saved = service.save(breedingAnimal);

        assertEquals(breedingAnimal, saved);

        verify(repository).save(breedingAnimal);
    }

    @Test
    void shouldFindBreedingAnimalById() {

        Long id = 1L;

        when(repository.findById(id)).thenReturn(Optional.of(breedingAnimal));

        Optional<BreedingAnimal> result = service.findById(id);

        assertTrue(result.isPresent());

        verify(repository).findById(id);

    }
    @Test
    void shouldFindAllAnimals() {

        List<BreedingAnimal> animals = List.of(breedingAnimal);

        when(repository.findAll()).thenReturn(animals);

        List<BreedingAnimal> result = service.findAll();

        assertEquals(animals, result);
        verify(repository).findAll();
    }
    
    @Test
    void shouldUpdateBreedingAnimal() {
        Long id = 10L;

        BreedingAnimal animal = new BreedingAnimal(id, 5L, BreedingRole.FEMALE, BreedingStatus.AVAILABLE_FOR_BREEDING
        );

        // Simula a busca e a persistência 
        when(repository.findById(id)).thenReturn(Optional.of(animal));
        when(repository.save(animal)).thenReturn(animal);

        // Executa a atualização usando novos dados do @BeforeEach
        BreedingAnimal result = service.update(id, breedingAnimal);

        // Verifica se preservou o ID original
        assertEquals(id, result.getId());

        // Verifica se os novos valores foram aplicados
        assertEquals(breedingAnimal.getAnimalId(), result.getAnimalId());

        assertEquals(breedingAnimal.getBreedingRole(),
             result.getBreedingRole());

        assertEquals(breedingAnimal.getBreedingStatus(),
             result.getBreedingStatus());

        // Verifica as interações com o Repository
        verify(repository).findById(id);
        verify(repository).save(animal);

    }

     @Test
    void shouldNotUpdateBreedingAnimalWithInexistentId() {
        Long id = 999L;

// Mockito
      when (repository.findById(id)).thenReturn(Optional.empty());

// JUnit 5
        assertThrows(IllegalArgumentException.class, () -> {
            service.update(id, breedingAnimal);
        });

// Mockito
        verify(repository).findById(id);

        verify(repository, never()).save(any());

    }
    
    @Test
    void shouldDeleteById() {

        Long id = 1L;

        service.deleteById(id);

        verify(repository).deleteById(id);

    }


}
