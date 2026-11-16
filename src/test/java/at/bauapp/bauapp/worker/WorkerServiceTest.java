package at.bauapp.bauapp.worker;

import at.bauapp.bauapp.worker.dto.CreateWorkerDto;
import at.bauapp.bauapp.worker.dto.UpdateWorkerDto;
import at.bauapp.bauapp.worker.exception.WorkerNotFoundException;
import at.bauapp.bauapp.worker.model.Role;
import at.bauapp.bauapp.worker.model.Worker;
import at.bauapp.bauapp.worker.repo.WorkerRepository;
import at.bauapp.bauapp.worker.service.WorkerService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Mockito einschalten: baut @Mock-Fakes und gibt sie in @InjectMocks//baut fake objects/repo
public class WorkerServiceTest {

    @Mock
    private WorkerRepository workerRepository; //Fake repo

    @InjectMocks
    private WorkerService workerService; //real service with fake repo in constructor

    @Test //This is a test method
    void findById_throwsException_whenWorkerDoesNotExist() {
        // Arrange: the fake repository finds nothing
        when(workerRepository.findById(999L)).thenReturn(Optional.empty());

        // Act + Assert: the service must throw ProjectNotFoundException
        assertThrows(WorkerNotFoundException.class, () ->workerService.findById(999L));

    }

    @Test
    void create_savesWorkerWithDataFromDto() {
        // Arrange: a DTO like the client would send
        CreateWorkerDto dto = new CreateWorkerDto(
                "Thomi",
                "Bauer",
               Role.WORKER,
                new BigDecimal("68") //New weil Bigdec is a class

        );

        when(workerRepository.save(any(Worker.class))) // when save() is called with any Worker...
                .thenAnswer(invocation -> invocation.getArgument(0));  //Mockito catches that call and packs everything about it into one object, the invocation:

        // Act
        Worker result = workerService.create(dto);

        // Assert
        assertEquals("Thomi", result.getFirstName());
        assertEquals(Role.WORKER, result.getRole());
        verify(workerRepository).save(any(Worker.class));
    }

    @Test
    void update_throwsException_whenWorkerDoesNotExist() {
        // Arrange: prepare the situation
        when(workerRepository.findById(999L)).thenReturn(Optional.empty());

        UpdateWorkerDto dto = new UpdateWorkerDto(
                "Thomi", "Bauer",
                Role.WORKER, new BigDecimal(89)
        );

        // Act + Assert: run it and check the result
        assertThrows(WorkerNotFoundException.class,  // which error you expect//
                () -> workerService.update(999L, dto));  // the code that should cause it
        verify(workerRepository, never()).save(any(Worker.class));
    }




}
