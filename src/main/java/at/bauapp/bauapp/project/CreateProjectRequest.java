package at.bauapp.bauapp.project;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateProjectRequest(
        String name,
        String client,
        String address,
        ProjectStatus status,
        LocalDate startDate,
        BigDecimal budget
) {
}

