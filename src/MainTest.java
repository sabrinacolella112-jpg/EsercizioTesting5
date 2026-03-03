import org.junit.Test;

import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.*;

 public class MainTest {

    @Test
    public void nuovaData() {
        String data = "2023-03-01T13:00:00Z";
        OffsetDateTime dateTime = OffsetDateTime.parse(data);
        String nuovaData = Main.nuovaData();
        assertEquals(dateTime.plusYears(1).plusDays(7).minusMonths(1).toString(), nuovaData);
    }
}