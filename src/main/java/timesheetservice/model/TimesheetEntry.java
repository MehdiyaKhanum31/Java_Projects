package timesheetservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "timesheetentry")
public class TimesheetEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Date is required")
    private LocalDate date;

    @NotNull(message = "Hours worked is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Hours must be greater than 0")
    @DecimalMax(value = "24.0", message = "Hours must be less than or equal to 24")
    private Double hoursWorked;

    @NotBlank(message = "Activity type is required")
    private String activityType;


    @Size(max = 255, message = "Notes cannot exceed 255 characters")
    private String notes;


    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Project ID is required")
    private Long projectId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TimesheetStatus status = TimesheetStatus.DRAFT; // default

    public TimesheetStatus getStatus() {
        return this.status;
    }

    public void setStatus(final TimesheetStatus status) {
        this.status = status;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return this.date;
    }

    public void setDate(final LocalDate date) {
        this.date = date;
    }

    public Double getHoursWorked() {
        return this.hoursWorked;
    }

    public void setHoursWorked(final Double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public String getActivityType() {
        return this.activityType;
    }

    public void setActivityType(final String activityType) {
        this.activityType = activityType;
    }

    public String getNotes() {
        return this.notes;
    }

    public void setNotes(final String notes) {
        this.notes = notes;
    }

    public Long getUserId() {
        return this.userId;
    }

    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    public Long getProjectId() {
        return this.projectId;
    }

    public void setProjectId(final Long projectId) {
        this.projectId = projectId;
    }
// Getters and Setters
}

