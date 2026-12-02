import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        BubbleSorter<Integer> bubbleSorter = new BubbleSorter<>();
        List<Integer> integerList = new ArrayList<>(List.of(5, 2, 6, 9, 12));

        System.out.println(integerList);
        System.out.println(SortChecker.isSorted(integerList));

        bubbleSorter.sort(integerList);
        System.out.println(integerList);
        System.out.println(SortChecker.isSorted(integerList));


        System.out.println(bubbleSorter.getComparisons());


    }
}