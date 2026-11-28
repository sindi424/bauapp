package at.bauapp.bauapp.timeentry.repo;

import at.bauapp.bauapp.timeentry.model.TimeEntry;
import at.bauapp.bauapp.worker.model.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TimeEntryRepository extends JpaRepository<TimeEntry,Long> {

    List<TimeEntry> findByProjectId(Long projectId);

}
