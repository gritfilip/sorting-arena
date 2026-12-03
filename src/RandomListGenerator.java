import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomListGenerator {

    public static List<Integer> makeRandomList(int listSize) {
        Random random = new Random();
        List<Integer> integerList = new ArrayList<>();

        for (int i = 0; i < listSize; i++) {
            integerList.add(random.nextInt(listSize));
        }
        return integerList;
    }
}
