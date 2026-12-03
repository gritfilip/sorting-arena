import java.util.List;

public class InsertionSorter<T extends Comparable<T>> extends AbstractSorter<T> {
    @Override
    public String getName() {
        return "Insertion sort";
    }

    @Override
    public void sort(List<T> list) {
        for (int i = 1; i < list.size(); i++) {
            int position = i;
            while (position > 0 && compare(list.get(position - 1), list.get(position)) > 0) {
                swap(list, position -1, position);
                position--;
            }
        }
    }
}
