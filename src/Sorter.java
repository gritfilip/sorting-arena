import java.util.List;
public interface Sorter<T extends Comparable<T>> {
    String getName();
    void sort(List<T> list);
    long getComparisons();
    void reset();
}