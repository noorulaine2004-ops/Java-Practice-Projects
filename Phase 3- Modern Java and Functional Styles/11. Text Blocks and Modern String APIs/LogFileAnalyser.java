import java.util.stream.*;
 
public class LogFileAnalyser {
    public static void main(String[] args) {
        String logs = """
                [2024-01-15 10:23:01] INFO  Server started on port 8080
                [2024-01-15 10:23:05] INFO  Database connected successfully
                [2024-01-15 10:24:11] WARN  High memory usage: 85%
                [2024-01-15 10:25:33] ERROR NullPointerException in UserService.java:142
                [2024-01-15 10:26:00] INFO  Request processed: GET /api/users (200)
                [2024-01-15 10:27:45] WARN  Slow query: 3200ms for SELECT * FROM orders
                [2024-01-15 10:28:10] ERROR Connection timeout to payment gateway
                [2024-01-15 10:29:00] INFO  Cache cleared successfully
                """;
 
        var lines = logs.lines()
            .map(String::strip)
            .filter(l -> !l.isBlank())
            .toList();
 
        var levelCounts = lines.stream()
            .collect(Collectors.groupingBy(line -> {
                if (line.contains("INFO"))  return "INFO";
                if (line.contains("WARN"))  return "WARN";
                if (line.contains("ERROR")) return "ERROR";
                return "OTHER";
            }, Collectors.counting()));
        System.out.println("1. Log level counts: " + levelCounts);
 
        System.out.println("\n2. ERROR messages:");
        lines.stream()
            .filter(l -> l.contains("ERROR"))
            .map(l -> l.replaceAll("^\\[.*?\\]\\s+ERROR\\s+", ""))
            .forEach(msg -> System.out.println("   [ERR] " + msg));
 
        System.out.println("\n3. Timeout-related:");
        lines.stream()
            .filter(l -> l.toLowerCase().contains("timeout"))
            .forEach(l -> System.out.println("   " + l));
 
        long total  = lines.size();
        long errors = levelCounts.getOrDefault("ERROR", 0L);
        long warns  = levelCounts.getOrDefault("WARN",  0L);
        long infos  = levelCounts.getOrDefault("INFO",  0L);
        System.out.printf("%n4. Summary: Total=%d | INFO=%d | WARN=%d | ERROR=%d%n",
            total, infos, warns, errors);
    }
}
