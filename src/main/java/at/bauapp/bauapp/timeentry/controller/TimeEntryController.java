package at.bauapp.bauapp.timeentry.controller;


import at.bauapp.bauapp.timeentry.dto.CreateTimeEntryDto;
import at.bauapp.bauapp.timeentry.dto.TimeEntryResponseDto;
import at.bauapp.bauapp.timeentry.model.TimeEntry;
import at.bauapp.bauapp.timeentry.service.TimeEntryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // This class answers web requests. Return values are sent back as JSON.
@RequestMapping("/time-entries")
public class TimeEntryController {


    private final TimeEntryService timeEntryService;

    public TimeEntryController(TimeEntryService timeEntryService) {
        this.timeEntryService = timeEntryService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TimeEntryResponseDto create(@Valid @RequestBody CreateTimeEntryDto dto)
    {
        return timeEntryService.create(dto);

    }

    @GetMapping
    public List<TimeEntryResponseDto> entriesByProjectId (@RequestParam Long projectId)
    {
        return timeEntryService.findByProject(projectId);

    }



}
