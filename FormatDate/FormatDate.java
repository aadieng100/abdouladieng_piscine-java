import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.*;
import java.util.Locale;

public class FormatDate {

    public static String formatToFullText(LocalDateTime dateTime) {
        if (dateTime == null) return null;
       DateTimeFormatter formatter = DateTimeFormatter.ofPattern("'Le' dd MMMM 'de l\\'an' yyyy 'à' HH'h'mm'm et 'ss's'", Locale.FRANCE);
       return dateTime.format(formatter);
    }

    public static String formatSimple(LocalDate date) {
        if (date == null) return null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM dd yy", Locale.ITALY);
        return date.format(formatter);
    }

    public static String formatIso(LocalTime time) {
        if (time == null) return null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss.nnnnnnn");
        return time.format(formatter);
    }

}
