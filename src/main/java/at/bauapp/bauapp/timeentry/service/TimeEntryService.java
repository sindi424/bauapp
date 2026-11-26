package at.bauapp.bauapp.timeentry.service;

import at.bauapp.bauapp.project.model.Project;
import at.bauapp.bauapp.project.service.ProjectService;
import at.bauapp.bauapp.timeentry.dto.CreateTimeEntryDto;
import at.bauapp.bauapp.timeentry.model.TimeEntry;
import at.bauapp.bauapp.timeentry.repo.TimeEntryRepository;
import at.bauapp.bauapp.worker.model.Worker;
import at.bauapp.bauapp.worker.service.WorkerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TimeEntryService {

    private final TimeEntryRepository timeEntryRepository;
    private final WorkerService workerService;
    private final ProjectService projectService;



    public TimeEntryService(TimeEntryRepository timeEntryRepository, WorkerService workerService, ProjectService projectService) {
        this.timeEntryRepository = timeEntryRepository;
        this.workerService=workerService;
        this.projectService=projectService;


    }

    @Transactional
    public TimeEntry create(CreateTimeEntryDto request) {

        Worker worker= workerService.findById(request.workerId());
        Project project=projectService.findById(request.projectId());

        TimeEntry timeEntry = new TimeEntry(

                worker,
                project,
                request.workDate(),
                request.hours(),
                request.note()

        );

        return timeEntryRepository.save(timeEntry);
    }
}


