package at.bauapp.bauapp.timeentry.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateTimeEntryDto(
        @NotNull Long workerId,                              // which worker // sends only numbers
        @NotNull Long projectId,                             // on which site// same here
        @NotNull LocalDate workDate,                         // which day
        @NotNull @Positive @DecimalMax("24") BigDecimal hours, // how many hours: more than 0, max 24
        @Size(max = 500) String note                         // optional comment
) {
}