import java.util.LinkedHashMap;
import java.util.SequencedMap;

/**
 * Sequenced collections represent collections with a defined encounter order.
 *
 * The {@code SequencedCollection}, {@code SequencedSet}, and
 * {@code SequencedMap} interfaces provide consistent first/last operations
 * and reversed views. Reversing produces a view in the opposite encounter
 * order rather than requiring a separately reordered copy.
 *
 * Sequenced collections are useful when an application needs consistent
 * access to both ends of ordered data, such as showing the newest and oldest
 * entries in a history or processing a queue in either direction.
 */
class Main {
    public static void main(String[] args) {
        SequencedMap<String, Integer> scores = new LinkedHashMap<>();
        scores.put("Ada", 98);
        scores.put("Linus", 92);
        scores.put("Grace", 100);

        System.out.println("First: " + scores.firstEntry());
        System.out.println("Last: " + scores.lastEntry());
        // The reversed view exposes the map's entries in the opposite order.
        System.out.println("Reverse order: " + scores.reversed());
    }
}
