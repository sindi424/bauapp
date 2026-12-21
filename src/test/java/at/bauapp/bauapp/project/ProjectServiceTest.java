package at.bauapp.bauapp.project;

import at.bauapp.bauapp.project.dto.CreateProjectDto;
import at.bauapp.bauapp.project.dto.UpdateProjectDto;
import at.bauapp.bauapp.project.exception.ProjectNotFoundException;
import at.bauapp.bauapp.project.model.Project;
import at.bauapp.bauapp.project.model.ProjectStatus;
import at.bauapp.bauapp.project.repo.ProjectRepository;
import at.bauapp.bauapp.project.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) //baut fake objects/repo
class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private ProjectService projectService; //real service with fake repo

    @Test
    void findById_throwsException_whenProjectDoesNotExist() {
        when(projectRepository.findById(999L)).thenReturn(Optional.empty());


        assertThrows(ProjectNotFoundException.class, () -> projectService.findById(999L));

    }

    @Test
    void create_savesProjectWithDataFromDto() {
        CreateProjectDto dto = new CreateProjectDto(
                "Schule Renovierung",
                "Stadt Wien",
                "Schulgasse 5, 1180 Wien",
                ProjectStatus.PLANNED,
                LocalDate.of(2027, 3, 1),
                new BigDecimal("480000")
        );
        when(projectRepository.save(any(Project.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Project result = projectService.create(dto);

        assertEquals("Schule Renovierung", result.getName());
        assertEquals(ProjectStatus.PLANNED, result.getStatus());
        verify(projectRepository).save(any(Project.class));
    }

    @Test
    void update_throwsException_whenProjectDoesNotExist() {
        when(projectRepository.findById(999L)).thenReturn(Optional.empty());

        UpdateProjectDto dto = new UpdateProjectDto(
                "Schule Renovierung", "Stadt Wien", "Schulgasse 5, 1180 Wien",
                ProjectStatus.ACTIVE, LocalDate.of(2027, 3, 1), new BigDecimal("480000")
        );

        assertThrows(ProjectNotFoundException.class, () -> projectService.update(999L, dto));
        verify(projectRepository, never()).save(any(Project.class));
    }



    }


