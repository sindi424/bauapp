package at.bauapp.bauapp.timeentry.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TimeEntryResponseDto(
        Long id,             // the entry's number (from the database)
        Long workerId,       // which worker, as a number
        String workerName,   // the readable name, e.g. "Tom Huber"
        Long projectId,      // which project, as a number
        String projectName,  // the readable name, e.g. "Schule Renovierung"
        LocalDate workDate,
        BigDecimal hours,
        String note
) {
}

