import java.util.ArrayList;
import java.util.List;

public class Arena {
    public static void main(String[] args) {

        List<Integer> randomList = new ArrayList<>(RandomListGenerator.makeRandomList(5000));
        List<String> algorithmNames = List.of("bubble", "insertion", "merge");

        String winnerName = "";
        long fastestTime = Long.MAX_VALUE;

        System.out.println("*** SORTERINGSARENAN ***");
        System.out.println("Storlek på listorna: " + randomList.size());
        System.out.println("===========================");

        for (String name : algorithmNames) {
            Sorter<Integer> sorter = SorterFactory.create(name);
            List<Integer> listToSort = new ArrayList<>(randomList);

            long startTime = System.nanoTime();
            sorter.sort(listToSort);
            long durationInMs = (System.nanoTime() - startTime) / 1_000_000;

            System.out.println(sorter.getName() + ": " + durationInMs + " ms");
            System.out.println("Antal jämförelser: " + sorter.getComparisons() + " st");
            System.out.println("==================");

            if (durationInMs < fastestTime) {
                fastestTime = durationInMs;
                winnerName = sorter.getName();
            }
        }
        System.out.println("Vinnare är: " + winnerName + " på " + fastestTime + " ms");
    }
}
