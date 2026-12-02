import java.util.List;

public class SortChecker {

    /**
     * Metod för att kolla om listan är sorterad
     *
     * @param list Listan som ska kollas
     * @return Ger tillbaka True om listan är sorterad
     * @param <T> Typen på det som ligger i listan måste gå att jämföra
     */
    public static <T extends Comparable<T>> boolean isSorted(List<T> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i).compareTo(list.get(i + 1)) > 0) {
                return false;
            }
        }
        return true;
    }
}
