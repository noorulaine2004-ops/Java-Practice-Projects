import java.util.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
 
public class EventScheduler {
    private final TreeMap<LocalTime,String> events = new TreeMap<>();
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("HH:mm");
 
    public void schedule(LocalTime t, String name) { events.put(t, name); }
 
    public Optional<String> nextEventAfter(LocalTime t) {
        Map.Entry<LocalTime,String> e = events.higherEntry(t);
        return e==null ? Optional.empty() : Optional.of(e.getKey().format(FMT)+" — "+e.getValue());
    }
 
    public Optional<String> currentOrPrevious(LocalTime t) {
        Map.Entry<LocalTime,String> e = events.floorEntry(t);
        return e==null ? Optional.empty() : Optional.of(e.getKey().format(FMT)+" — "+e.getValue());
    }
 
    public List<String> eventsInRange(LocalTime from, LocalTime to) {
        List<String> result = new ArrayList<>();
        events.subMap(from, true, to, true).forEach((t,n) -> result.add(t.format(FMT)+" — "+n));
        return result;
    }
 
    public void printSchedule() {
        System.out.println("=== Schedule ===");
        events.forEach((t,n) -> System.out.printf("  %s  %s%n", t.format(FMT), n));
    }
 
    public static void main(String[] args) {
        var s = new EventScheduler();
        s.schedule(LocalTime.of(9,0),  "Standup");
        s.schedule(LocalTime.of(10,30),"Design review");
        s.schedule(LocalTime.of(11,0), "Code review");
        s.schedule(LocalTime.of(13,0), "Lunch");
        s.schedule(LocalTime.of(14,30),"Client call");
        s.schedule(LocalTime.of(15,0), "Sprint planning");
        s.schedule(LocalTime.of(16,30),"Tech demo");
        s.schedule(LocalTime.of(17,0), "Team retro");
        s.printSchedule();
        System.out.println("\nNext after 11:30: " + s.nextEventAfter(LocalTime.of(11,30)).orElse("none"));
        System.out.println("At/before 14:00:  " + s.currentOrPrevious(LocalTime.of(14,0)).orElse("none"));
        System.out.println("Range 10-14:      " + s.eventsInRange(LocalTime.of(10,0), LocalTime.of(14,0)));
    }
}
