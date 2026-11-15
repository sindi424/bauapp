package at.bauapp.bauapp.project;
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

    public Project create(CreateProjectRequest request) {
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

}


