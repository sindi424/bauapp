package at.bauapp.bauapp.project;
import at.bauapp.bauapp.project.dto.CreateProjectDto;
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


}


