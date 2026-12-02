public class SorterFactory {
    public static <T extends Comparable<T>> Sorter<T> create(String name) {
        return switch (name) {
            case "bubble" -> new BubbleSorter<>();
            case "insertion" -> new InsertionSorter<>();
            // Fyll på med fler algoritmer här
            default -> throw new IllegalArgumentException("Okänd algoritm: " + name);
        };
    }
}