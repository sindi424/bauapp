package at.bauapp.bauapp.project;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private ProjectService projectService;

    @Test
    void findById_throwsException_whenProjectDoesNotExist() {
        // Arrange: the fake repository finds nothing
        when(projectRepository.findById(999L)).thenReturn(Optional.empty());


        // Act + Assert: the service must throw ProjectNotFoundException
        assertThrows(ProjectNotFoundException.class, () -> projectService.findById(999L));


    }


}
