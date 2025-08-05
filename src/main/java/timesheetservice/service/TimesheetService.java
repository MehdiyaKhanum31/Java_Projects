package timesheetservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import timesheetservice.exception.TimesheetEntryException;
import timesheetservice.model.TimesheetEntry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import timesheetservice.model.TimesheetStatus;
import timesheetservice.repository.TimesheetRepository;

import java.util.List;

@Service
public class TimesheetService {

    @Autowired
    private TimesheetRepository repository;


    @Autowired
    private EmailService emailService;

    private static final Logger logger = LoggerFactory.getLogger(TimesheetService.class);

    public TimesheetEntry addEntry(TimesheetEntry entry) {
        logger.info("Adding timesheet entry for user ID: {}", entry.getUserId()); return repository.save(entry);
    }

    public List<TimesheetEntry> getWeeklySummary(Long userId) {

        logger.info("Fetching weekly summary for user ID: {}", userId);

        List<TimesheetEntry> entries = repository.findByUserId(userId);
        if (entries.isEmpty()) {
            logger.warn("No entries found for user ID: {}", userId);
            throw new TimesheetEntryException("No timesheet entries found for user ID: " + userId);
        }
        return entries;
    }

    // ✅ Submit Timesheet
    public void submitEntry(Long id) {
        TimesheetEntry entry = repository.findById(id)
                .orElseThrow(() -> new TimesheetEntryException("Entry not found"));
        entry.setStatus(TimesheetStatus.SUBMITTED);
        repository.save(entry);
        logger.info("Timesheet entry {} submitted.", id);
    }

    // ✅ Approve Timesheet
    public void approveEntry(Long id) {
        TimesheetEntry entry = repository.findById(id)
                .orElseThrow(() -> new TimesheetEntryException("Entry is not found"));
        entry.setStatus(TimesheetStatus.APPROVED);
        repository.save(entry);
        logger.info("Timesheet entry {} approved.", id);


        emailService.sendStatusChangeEmail("user@example.com", "Timesheet Approved",
                "Your timesheet has been approved.");

    }

    // ✅ Reject Timesheet
    public void rejectEntry(Long id) {
        TimesheetEntry entry = repository.findById(id)
                .orElseThrow(() -> new TimesheetEntryException("Entry does't not found"));
        entry.setStatus(TimesheetStatus.REJECTED);
        repository.save(entry);
        logger.info("Timesheet entry {} rejected.", id);
    }

}

