import java.util.Random;
import java.util.HashMap;
public class ShuffleAssignment {
    static Random r = new Random();

    public static void main(String[] args) {
        //Shuffle method
        System.out.println("slowshuffle: ");
        printArray(slowShuffle(10));
        //Biased method
        System.out.println("biasedshuffle:");
        printArray(biasedShuffle(10));
        //Unbiased method
        System.out.println("unbiasedshuffle:");
        printArray(unbiasedShuffle(10));
        //For printing subtle difference on biased
        System.out.println("\nTesting biased shuffle with N=3(60 000 times)");
        testShuffle(3, 60000, false);
        //For printing subtle difference for unbiased
        System.out.println("\nTesting unbiased shuffle with N=3(60 000 times)");
        testShuffle(3, 60000, true);

    }

    public static void printArray(int[] numbers) {
        for (int index = 0; index < numbers.length; index++) {
            System.out.print(numbers[index] + " ");
        }
        System.out.println();
    }

    //  Slow shuffle
    public static int[] slowShuffle(int size) {
        int[] numbers = createSequentialArray(size);

        for (int position = 0; position < size; position++) {
            int randomIndex = r.nextInt(size);

            int temporaryValue = numbers[position];
            numbers[position] = numbers[randomIndex];
            numbers[randomIndex] = temporaryValue;
        }

        return numbers;
    }

    //Biased shuffle
    public static int[] biasedShuffle(int size) {
        int[] numbers = createSequentialArray(size);

        for (int position = 0; position < size; position++) {
            int randomIndex = r.nextInt(size);

            int temporaryValue = numbers[position];
            numbers[position] = numbers[randomIndex];
            numbers[randomIndex] = temporaryValue;
        }

        return numbers;
    }

    //Unbiased shuffle (Fisher-Yates)
    public static int[] unbiasedShuffle(int size) {
        int[] numbers = createSequentialArray(size);

        for (int currentIndex = size - 1; currentIndex > 0; currentIndex--) {
            int randomIndex = r.nextInt(currentIndex + 1);

            int temporaryValue = numbers[currentIndex];
            numbers[currentIndex] = numbers[randomIndex];
            numbers[randomIndex] = temporaryValue;
        }

        return numbers;
    }

    static void testShuffle(int N, int times, boolean unbiased) {
        HashMap<String, Integer> D = new HashMap<>();

        for (int m = 0; m < times; m++) {
            int[] answer;

            if (unbiased) {
                answer = unbiasedShuffle(N);
            } else {
                answer = biasedShuffle(N);
            }

            String key = "";
            for (int i = 0; i < N; i++) {
                key = key + answer[i];
            }

            if (!D.containsKey(key)) {
                D.put(key, 1);  // first time seen
            } else {
                D.put(key, D.get(key) + 1);  // increment count
            }
        }

        for (String key : D.keySet()) {
            System.out.println(key + " " + D.get(key));
        }
    }

    // Helper method
    public static int[] createSequentialArray(int length) {
        int[] numbers = new int[length];

        for (int counter = 0; counter < length; counter++) {
            numbers[counter] = counter;
        }

        return numbers;
    }
}



