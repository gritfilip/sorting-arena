import java.util.List;

public class BubbleSorter<T extends Comparable<T>> extends AbstractSorter<T> {
    @Override
    public String getName() {
        return "Bubble sort";
    }

    @Override
    public void sort(List<T> list) {
        for (int round = 0; round < list.size() - 1; round++) {
            for (int i = 0; i < list.size() - 1; i++) {
                if (compare(list.get(i), list.get(i + 1)) > 0) {
                    swap(list, i, i + 1);
                }
            }
        }
    }
}
