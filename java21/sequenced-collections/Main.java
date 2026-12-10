import java.util.LinkedHashMap;
import java.util.SequencedMap;

// SequencedMap standardizes first/last access and a reversed view for ordered maps.
class Main {
    public static void main(String[] args) {
        SequencedMap<String, Integer> scores = new LinkedHashMap<>();
        scores.put("Ada", 98);
        scores.put("Linus", 92);
        scores.put("Grace", 100);

        System.out.println("First: " + scores.firstEntry());
        System.out.println("Last: " + scores.lastEntry());
        // reversed() presents the same entries in the opposite encounter order.
        System.out.println("Reverse order: " + scores.reversed());
    }
}
