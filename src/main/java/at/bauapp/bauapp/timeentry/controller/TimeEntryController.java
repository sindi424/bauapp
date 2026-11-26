package at.bauapp.bauapp.timeentry.controller;


import at.bauapp.bauapp.timeentry.dto.CreateTimeEntryDto;
import at.bauapp.bauapp.timeentry.model.TimeEntry;
import at.bauapp.bauapp.timeentry.service.TimeEntryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController // This class answers web requests. Return values are sent back as JSON.
@RequestMapping("/time-entries")  // Every address in this controller starts with /workers.
public class TimeEntryController {


    private final TimeEntryService timeEntryService;

    public TimeEntryController(TimeEntryService timeEntryService) {
        this.timeEntryService = timeEntryService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // Answer 201 Created instead of the default 200
    public TimeEntry create(@Valid @RequestBody CreateTimeEntryDto dto)
    {
        // @RequestBody: turn the JSON from the request into a CreateWorkerDto
        // @Valid: check the DTO's rules (@NotBlank etc.) first. If one fails → 400
        return timeEntryService.create(dto);// Pass it to the service, send the saved worker back

    }

}
