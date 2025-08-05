package timesheetservice.repository;

import timesheetservice.model.TimesheetEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import timesheetservice.model.TimesheetStatus;

import java.util.List;

public interface TimesheetRepository extends JpaRepository<TimesheetEntry, Long> {
    // Existing method
    List<TimesheetEntry> findByUserId(Long userId);

    // 🔍 New method: Filter by user and status
    List<TimesheetEntry> findByUserIdAndStatus(Long userId, TimesheetStatus status);

    // 🔍 Optional: Find all entries by status (e.g., for manager dashboard)
    List<TimesheetEntry> findByStatus(TimesheetStatus status);

}

