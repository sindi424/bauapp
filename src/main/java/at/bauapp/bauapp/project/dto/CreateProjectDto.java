package at.bauapp.bauapp.project.dto;

import at.bauapp.bauapp.project.model.ProjectStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateProjectDto(
        @NotBlank @Size(max = 200) String name,
        @Size(max = 200) String client,
        @Size(max = 300) String address,
        @NotNull ProjectStatus status,
        LocalDate startDate,
        @PositiveOrZero BigDecimal budget
) {
}
