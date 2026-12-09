import java.util.LinkedHashMap;
import java.util.SequencedMap;

// SequencedMap adds first/last and reversed views to insertion-ordered maps.
class Main {
    public static void main(String[] args) {
        SequencedMap<String, Integer> scores = new LinkedHashMap<>();
        scores.put("Ada", 98);
        scores.put("Linus", 92);
        scores.put("Grace", 100);

        System.out.println("First: " + scores.firstEntry());
        System.out.println("Last: " + scores.lastEntry());
        System.out.println("Reverse order: " + scores.reversed());
    }
}
