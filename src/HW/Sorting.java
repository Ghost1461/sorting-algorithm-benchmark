package HW;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class Sorting {
    private static final String[] SIZES = {"1K", "10K", "100K"};
    private static final int[] COUNTS = {1000, 10000, 100000};
    private static final String[] STYLES = {"random", "increasing", "decreasing"};
    private static final String[] ALGORITHMS = {"insertionsort", "mergesort", "heapsort", "quicksort"};

    public static void main(String[] args) throws IOException {
        boolean all = args.length > 0 && args[0].equals("--all");
        Path inputDir = Path.of(args.length > 1 ? args[1] : "data");
        Path outputDir = Path.of(args.length > 2 ? args[2] : "output");
        if (all) {
            for (int size = 0; size < SIZES.length; size++) {
                int[] input = read(inputDir, size);
                for (int style = 0; style < STYLES.length; style++)
                    for (int algorithm = 0; algorithm < ALGORITHMS.length; algorithm++)
                        run(input, size, style, algorithm, outputDir);
            }
        } else {
            try (Scanner scanner = new Scanner(System.in)) {
                int size = choose(scanner, "Input size", SIZES);
                int style = choose(scanner, "Input style", STYLES);
                int algorithm = choose(scanner, "Sorting algorithm", ALGORITHMS);
                run(read(inputDir, size), size, style, algorithm, outputDir);
            }
        }
    }

    private static int choose(Scanner scanner, String prompt, String[] options) {
        System.out.println(prompt + ":");
        for (int i = 0; i < options.length; i++) System.out.println((i + 1) + " - " + options[i]);
        int index = scanner.nextInt() - 1;
        if (index < 0 || index >= options.length) throw new IllegalArgumentException("Invalid selection");
        return index;
    }

    private static int[] read(Path directory, int size) throws IOException {
        return new TextReader().Read(directory.resolve(SIZES[size] + "_random_input.txt").toString(), COUNTS[size]);
    }

    private static void run(int[] original, int size, int style, int algorithm, Path outputDir) throws IOException {
        int[] input = original.clone();
        int[] expected = original.clone();
        Arrays.sort(expected);
        if (style == 1) input = expected.clone();
        if (style == 2) {
            input = expected.clone();
            for (int i = 0; i < input.length / 2; i++) {
                int j = input.length - 1 - i;
                int t = input[i]; input[i] = input[j]; input[j] = t;
            }
        }
        Sort_Type sorter = new Sort_Type();
        long start = System.nanoTime();
        switch (algorithm) {
            case 0: sorter.Insertion(input); break;
            case 1: sorter.mergeSort(input); break;
            case 2: sorter.heapSort(input); break;
            case 3: sorter.quickSort(input); break;
            default: throw new IllegalArgumentException("Invalid algorithm");
        }
        double elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
        if (!Arrays.equals(input, expected)) throw new IllegalStateException("Sort produced an incorrect result");
        new TextWriter().writeToFile(input, ALGORITHMS[algorithm], SIZES[size], STYLES[style], outputDir);
        System.out.printf(Locale.ROOT, "%s,%s,%s,%.6f ms,verified%n",
                ALGORITHMS[algorithm], SIZES[size], STYLES[style], elapsedMs);
    }
}
