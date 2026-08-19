import java.time.LocalDate;
import java.util.*;

public class HabitTracker {
    private static final Map<String, Set<LocalDate>> habits = new LinkedHashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("tracker> ");
            String command = sc.next().toLowerCase();
            if (command.equals("exit")) break;

            if (command.equals("add")) {
                String name = sc.next();
                habits.putIfAbsent(name, new HashSet<>());
                System.out.println("Added: " + name);
            } else if (command.equals("complete")) {
                String name = sc.next();
                Set<LocalDate> dates = habits.get(name);
                if (dates == null) System.out.println("Habit not found");
                else { dates.add(LocalDate.now()); System.out.println("Completed today"); }
            } else if (command.equals("list")) {
                habits.forEach((name, dates) -> System.out.println(name + " -> " + dates.size() + " completions"));
            } else if (command.equals("streak")) {
                String name = sc.next();
                Set<LocalDate> dates = habits.get(name);
                if (dates == null) { System.out.println("Habit not found"); continue; }
                int streak = 0;
                LocalDate day = LocalDate.now();
                while (dates.contains(day)) { streak++; day = day.minusDays(1); }
                System.out.println("Current streak: " + streak + " day(s)");
            } else {
                System.out.println("Use add, complete, list, streak, or exit");
            }
        }
        sc.close();
    }
}
