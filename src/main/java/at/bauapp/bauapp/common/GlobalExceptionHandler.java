package at.bauapp.bauapp.common;

import at.bauapp.bauapp.project.exception.ProjectNotFoundException;
import at.bauapp.bauapp.worker.exception.WorkerNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {




    // Handles validation errors: runs when @Valid finds a broken rule in a DTO (e.g. @NotBlank)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException ex) {

        // Build the basic error answer: status 400 + a general message
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "Validation failed");

        // Empty list of pairs: field name → error message
        Map<String, String> errors = new HashMap<>();
        // Go through every field that broke a rule, and add it to the list
        // e.g. "firstName" → "must not be blank"
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

        // Attach the list to the answer as an extra field called "errors"
        problem.setProperty("errors", errors);
        // Send it back. Spring turns it into JSON
        return problem;
    }

    //First Exception for Project

    @ExceptionHandler(ProjectNotFoundException.class)
    public ProblemDetail handleNotFound(ProjectNotFoundException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    //Worker not found exception
    @ExceptionHandler(WorkerNotFoundException.class)
    public ProblemDetail handleWorkerNotFound(WorkerNotFoundException ex)
    {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }
}


