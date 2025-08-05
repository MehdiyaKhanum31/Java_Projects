import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import timesheetservice.model.TimesheetEntry;
import timesheetservice.repository.TimesheetRepository;
import timesheetservice.service.TimesheetService;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class TimesheetServiceTest {

    @Mock
    private TimesheetRepository repository;

    @InjectMocks
    private TimesheetService service;

    @Test
    void testAddEntry() {
        TimesheetEntry entry = new TimesheetEntry();
        entry.setUserId(1L);
        entry.setHoursWorked(8.0);

        Mockito.when(repository.save(entry)).thenReturn(entry);

        TimesheetEntry result = service.addEntry(entry);
        Assertions.assertEquals(8.0, result.getHoursWorked());
    }
}

