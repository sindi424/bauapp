package at.bauapp.bauapp.project.service;
import at.bauapp.bauapp.project.model.Project;
import at.bauapp.bauapp.project.exception.ProjectNotFoundException;
import at.bauapp.bauapp.project.repo.ProjectRepository;
import at.bauapp.bauapp.project.dto.CreateProjectDto;
import at.bauapp.bauapp.project.dto.UpdateProjectDto;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class ProjectService {
    private final ProjectRepository projectRepository;


    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<Project> findAll() {
        return projectRepository.findAll();
    }

    public Project create(CreateProjectDto request) {
        Project project = new Project(
                request.name(),
                request.client(),
                request.address(),
                request.status(),
                request.startDate(),
                request.budget()
        );
        return projectRepository.save(project);
    }

    public Project findById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
    }

    public Project update(Long id, UpdateProjectDto dto) {
        Project project = findById(id);
        project.update(
                dto.name(),
                dto.client(),
                dto.address(),
                dto.status(),
                dto.startDate(),
                dto.budget()
        );
        return projectRepository.save(project);
    }

    public void delete(Long id) {
        Project project = findById(id);
        projectRepository.delete(project);
    }


}


