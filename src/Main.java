import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String dataModificata = nuovaData();
        System.out.println(dataModificata);

    }
    public static String nuovaData(){
        String data = "2023-03-01T13:00:00Z";
        OffsetDateTime dateTime = OffsetDateTime.parse(data);
        OffsetDateTime nuovaData = dateTime.plusYears(1).plusDays(7).minusMonths(1);
        DateTimeFormatter località = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss").withLocale(Locale.ITALY);
        return nuovaData.toString();
    }
}
