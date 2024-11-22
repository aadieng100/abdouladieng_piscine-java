import java.time.LocalDate.*;
import java.time.LocalTime.*;
import java.time.format.DateTimeFormatter;
import java.time.*;
import java.util.Locale;

public class ParseDate {

    public static LocalDateTime parseIsoFormat(String stringDate) {
        if (stringDate == null) return null;
        try {
            return LocalDateTime.parse(stringDate);
        }catch(DateTimeException e) {
            throw new IllegalArgumentException("Invalid date format : " + stringDate, e);
        }
    }

    public static LocalDate parseFullTextFormat(String stringDate) {
        if (stringDate == null) return null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE dd MMMM yyyy", Locale.FRENCH); 
        try {
            return LocalDate.parse(stringDate, formatter);
        }catch (DateTimeException e) {
            throw new IllegalArgumentException("Invalid date format : " + stringDate, e);
        }
    }

    public static LocalTime parseTimeFormat(String stringDate) {
        if (stringDate == null) return null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh 'heures' B, mm 'minutes et' ss 'secondes'", Locale.FRANCE);
        try {
            return LocalTime.parse(stringDate, formatter);
        }catch (DateTimeException e) {
            throw new IllegalArgumentException("Invalid date format: " + stringDate, e);
        }
    }

}
