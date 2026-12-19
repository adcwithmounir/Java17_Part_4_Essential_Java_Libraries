import java.time.*;

public class SeasonSchedule {

    public static void main(String[] args) {
        var premiere = LocalDate.of(2026, Month.JANUARY, 30);
        var start = LocalTime.of(21, 0);
        System.out.println("Premiere: " + premiere + " at " + start);
        var runtime = Duration.ofMinutes(52);
        var ends = start.plus(runtime);
        System.out.println("Runtime: " + runtime + ", ends at " + ends);
        var weekly = Period.ofWeeks(1);
        var date = premiere;
        for (int episode = 1; episode <= 4; episode++) {
            System.out.println("Episode " + episode + ": " + date);
            date = date.plus(weekly);
        }
        var zone = ZoneId.of("US/Eastern");
        var live = ZonedDateTime.of(premiere, start, zone);
        System.out.println("Live in New York: " + live);
        System.out.println("Same moment in GMT: " + live.toInstant());
    }
}
