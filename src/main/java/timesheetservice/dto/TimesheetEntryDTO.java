package timesheetservice.dto;

import jakarta.validation.constraints.*;


import java.time.LocalDate;

public class TimesheetEntryDTO {

    @NotNull(message = "Date is required")
    private LocalDate date;

    @NotNull(message = "Hours worked is required")
    @DecimalMin(value = "0.0", inclusive = false)
    @DecimalMax(value = "24.0")
    private Double hoursWorked;

    @NotBlank(message = "Activity type is required")
    private String activityType;

    @Size(max = 255)
    private String notes;

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Project ID is required")
    private Long projectId;


    // Getters and Setters
}

