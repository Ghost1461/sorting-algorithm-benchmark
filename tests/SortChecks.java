package HW;
import java.util.Arrays;
import java.util.Random;

public class SortChecks {
    public static void main(String[] args) {
        Sort_Type s = new Sort_Type();
        int[][] examples = {{}, {5}, {4,4,4}, {3,-2,5,0,-2}, {Integer.MAX_VALUE,Integer.MIN_VALUE,0}};
        for (int[] a : examples) check(a, s);
        Random rng = new Random(123);
        for (int j = 0; j < 100; j++) {
            int[] a = rng.ints(j, -20, 21).toArray();
            check(a, s);
        }
        System.out.println("All 420 sorting checks passed.");
    }
    private static void check(int[] a, Sort_Type s) {
        int[] expected = a.clone();
        Arrays.sort(expected);
        int[] x = a.clone(); s.Insertion(x); verify(x, expected);
        x = a.clone(); s.mergeSort(x); verify(x, expected);
        x = a.clone(); s.heapSort(x); verify(x, expected);
        x = a.clone(); s.quickSort(x); verify(x, expected);
    }
    private static void verify(int[] result, int[] expected) {
        if (!Arrays.equals(result, expected)) throw new AssertionError(Arrays.toString(result));
    }
}
