import java.util.ArrayList;
import java.util.List;

public class MergeSorter <T extends Comparable<T>> extends AbstractSorter<T>{
    @Override
    public String getName() {
        return "Merge sorter";
    }

    @Override
    public void sort(List<T> list) {
        if (list.size() <= 1) {
            return;
        }
        // delar listan på 2
        int middle = list.size() / 2;
        // En lista för vänster, börjar på plats 0 och slutar på platsen innan middle
        List<T> left = new ArrayList<>(list.subList(0, middle));
        // En lista för höger, börjar på platsen middle och slutar på platsen innan listans storlek
        List<T> right = new ArrayList<>(list.subList(middle, list.size()));

        // Sortera vänstra halvan och högra halvan med samma metod
        sort(left);
        sort(right);

        // Tre variabler för att hålla koll på "korten"
        int leftIndex = 0;
        int rightIndex = 0;
        int listIndex = 0;

        while (leftIndex < left.size() && rightIndex < right.size()) {
            // Om kortet i vänstra högen är mindre eller lika jämfört med kortet i högra högen
            // Kollar samma plats ("leftIndex" "rightIndex")
            if (compare(left.get(leftIndex), right.get(rightIndex)) <= 0 ) {
                // Hämtar första platsen och stoppar in det nya
                list.set(listIndex, left.get(leftIndex));
                // Höjer räknarna så vi rör oss mot höger i listan
                leftIndex++;
                listIndex++;
            } else {
                list.set(listIndex, right.get(rightIndex));
                rightIndex++;
                listIndex++;
            }
        }

        // Det kan finnas fler "kort" kvar i någon av listorna
        while (leftIndex < left.size()) {
            list.set(listIndex, left.get(leftIndex));
            leftIndex++;
            listIndex++;
        }

        while (rightIndex < right.size()) {
            list.set(listIndex, right.get(rightIndex));
            rightIndex++;
            listIndex++;
        }
    }
}
