import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        BubbleSorter<Integer> bubbleSorter = new BubbleSorter<>();
        InsertionSorter<Integer> insertionSorter = new InsertionSorter<>();
        List<Integer> integerList = new ArrayList<>(List.of(5, 2, 6, 9, 12));
        List<Integer> integerList1 = new ArrayList<>(List.of(14,23,12,5,9,2));

        //Bubble
        System.out.println("***" + bubbleSorter.getName() + "***");
        System.out.println(integerList);
        System.out.println(SortChecker.isSorted(integerList));
        bubbleSorter.sort(integerList);
        System.out.println(integerList);
        System.out.println(SortChecker.isSorted(integerList));
        System.out.println(bubbleSorter.getName() + ". Antal räkningar: " + bubbleSorter.getComparisons());

        System.out.println("");

        //Insertion
        System.out.println("***" + insertionSorter.getName() + "***");
        System.out.println(integerList1);
        System.out.println(SortChecker.isSorted(integerList1));
        insertionSorter.sort(integerList1);
        System.out.println(integerList1);
        System.out.println(SortChecker.isSorted(integerList1));
        System.out.println(insertionSorter.getName() + ". Antal räkningar: " + insertionSorter.getComparisons());







    }
}