import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {


        BubbleSorter<Student> bubbleSorter = new BubbleSorter<>();
        InsertionSorter<Integer> insertionSorter = new InsertionSorter<>();
        MergeSorter<Integer> mergeSorter = new MergeSorter<>();
        List<Integer> integerList = new ArrayList<>(List.of(5, 2, 6, 9, 12));
        List<Integer> integerList1 = new ArrayList<>(List.of(14,23,12,5,9,2));
        List<Integer> integerList2 = new ArrayList<>(List.of(22,76,5,4,9,293));
/*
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

        System.out.println("");

        //Merge
        System.out.println("***" + mergeSorter.getName() + "***");
        System.out.println(integerList2);
        System.out.println(SortChecker.isSorted(integerList2));
        mergeSorter.sort(integerList2);
        System.out.println(integerList2);
        System.out.println(SortChecker.isSorted(integerList2));
        System.out.println(mergeSorter.getName() + ". Antal räkningar: " + mergeSorter.getComparisons());

        System.out.println("");

         */

        // Student
        List<Student> students = new ArrayList<>(List.of(
                new Student("Filip", 85),
                new Student("Olivia", 92),
                new Student("Robin", 54)
        ));
        System.out.println(students);
        bubbleSorter.sort(students);
        System.out.println(students);
    }
}