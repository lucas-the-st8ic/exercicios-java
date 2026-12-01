package ExercisesCodeWars.Kyu7.min_sum_of_array;


import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.stream.IntStream;

public class Solution {

    public static int minSum(int[] passed) {

        Arrays.sort(passed);

        int sum = 0;
        int arraySize = passed.length;
        for (int i = 0; i < arraySize / 2 ; i++) {
            sum += passed[i] * passed[arraySize - 1 - i];
        }
        return sum;
    }

    public static int minSum2(int[] passed) {

        Arrays.sort(passed);
        int arraySize = passed.length;
        int left = 0;
        int right = arraySize - 1;

        int sum = 0;

        for ( ; left < right ; left++, right--) {
            sum += passed[left] * passed[right];
        }
        return sum;
    }

    public static int minSumStream(int[] passed) {

        Arrays.sort(passed);
        int arraySize = passed.length;

        int sum = IntStream.range(0, arraySize / 2)
                .map( i -> passed[i] * passed[arraySize - 1 - i] ).sum();

        return sum;
    }

    public static int minSumStream2(int[] passed) {

        int[] sorted = Arrays.stream(passed).sorted().toArray();
        int sum = IntStream
                .range(0, sorted.length / 2)
                .map(i -> sorted[i] *
                        sorted[sorted.length - 1 - i])
                .sum();

        return sum;
    }



    public static int minSumDeque(int[] passed) {
        Deque<Integer> deque = new ArrayDeque<>();

// Ordena os elementos via stream
// (sem alterar o array original) e popula a fila dupla
        Arrays.stream(passed)
                .sorted()
                .forEach(deque::addLast);

        int sum = 0;

// Enquanto houver elementos, extrai simultaneamente
// o menor (início) e o maior (fim)
        while (!deque.isEmpty()) {
            sum += deque.pollFirst() * deque.pollLast();
        }
        return sum;
    }
}
