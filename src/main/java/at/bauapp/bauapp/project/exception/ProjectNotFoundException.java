package at.bauapp.bauapp.project.exception;

public class ProjectNotFoundException extends RuntimeException { //my class is a special vrsion of Runtime Exception

    public ProjectNotFoundException(Long id) {
        super("Project " + id + " not found");
    }
}