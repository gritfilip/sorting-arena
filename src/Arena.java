import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Arena {
    public static void main(String[] args) {

        int[] sizes = {1000, 5000, 10000};
        for (int size : sizes) {
            List<Integer> randomList = RandomListGenerator.makeRandomList(size);
            Collections.sort(randomList);
            Collections.reverse(randomList);
            List<String> algorithmNames = List.of("bubble", "insertion", "merge");

            String winnerName = "";
            long fastestTime = Long.MAX_VALUE;

            System.out.println("*** SORTERINGSARENAN ***");
            System.out.println("Storlek på listan: " + size);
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
            System.out.println("Vinnare när listan var: " + size + " är: " + winnerName + " på " + fastestTime + " ms");
            System.out.println("==================");
        }
    }
}
