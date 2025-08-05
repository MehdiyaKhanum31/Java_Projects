package timesheetservice.controller;

import jakarta.validation.Valid;
import timesheetservice.exception.TimesheetEntryException;
import timesheetservice.model.TimesheetEntry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import timesheetservice.service.TimesheetService;

import java.util.List;

@RestController
@RequestMapping("/api/timesheet")
public class TimesheetController {

    @Autowired
    private TimesheetService service;

    @PostMapping("/add")
    public ResponseEntity<TimesheetEntry> addEntry(@Valid @RequestBody TimesheetEntry entry) {

        try {
            TimesheetEntry savedEntry = service.addEntry(entry);
            return ResponseEntity.ok(savedEntry);
        } catch (Exception e) {
            throw new TimesheetEntryException("Failed to add timesheet entry: " + e.getMessage());
        }

    }

    @GetMapping("/week/{userId}")
    public ResponseEntity<List<TimesheetEntry>> getWeeklySummary(@PathVariable("userId") Long userId) {
        return ResponseEntity.ok(service.getWeeklySummary(userId));
    }

    @PutMapping("/submit/{id}")
    public ResponseEntity<String> submitEntry(@PathVariable Long id) {
        service.submitEntry(id);
        return ResponseEntity.ok("Timesheet submitted.");
    }

    @PutMapping("/approve/{id}")
    public ResponseEntity<String> approveEntry(@PathVariable Long id) {
        service.approveEntry(id);
        return ResponseEntity.ok("Timesheet approved.");
    }

    @PutMapping("/reject/{id}")
    public ResponseEntity<String> rejectEntry(@PathVariable Long id) {
        service.rejectEntry(id);
        return ResponseEntity.ok("Timesheet rejected.");
    }

}
