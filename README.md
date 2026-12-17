# Sorting Algorithm Benchmark

A Java algorithm analysis project comparing the behavior of Insertion Sort,
Merge Sort, Heap Sort and Quick Sort across different input sizes and orders.
Originally developed for CME2204 Algorithm Analysis at Dokuz Eylül University
(May 2025).

## Experimental Design

Four sorting algorithms are evaluated on the same integer arrays in three
input orders and at three sizes, producing 36 combinations:

- **Sizes:** 1,000, 10,000 and 100,000 integers.
- **Input orders:** random, increasing and decreasing.
- **Measurement:** elapsed time for sorting only, in milliseconds.
- **Validation:** every sorted output is compared with Java's reference sort
  outside the timed section.

Arrays are cloned so every algorithm receives identical input for a given
size and order. Increasing/decreasing inputs use the same multiset of numbers.
The original course input files were not present in the archive. The
included replacement files are deterministic pseudo-random integers generated
with Python's Random using seed 42 + n and values from -1,000,000 to 1,000,000.

## Algorithm Properties

| Algorithm | Best case | Average case | Worst case | Stable | Auxiliary space |
| --- | --- | --- | --- | --- | --- |
| Insertion Sort | O(n) | O(n²) | O(n²) | Yes | O(1) |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | Yes | O(n) |
| Heap Sort | O(n log n)* | O(n log n) | O(n log n) | No | O(log n) recursion |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | No | O(log n) recursion |

*Conventional heap sort bound; all-equal inputs can be processed faster.
Stability describes the underlying algorithms, not distinguishable identities
of equal integer values. All four are comparison-based; Merge Sort and Quick
Sort additionally use divide and conquer.

Quick Sort retains the original last-element pivot and partition algorithm,
but recurses into the smaller partition and iterates over the larger one.
This bounds recursion depth while preserving the quadratic worst-case time
on monotonic and all-equal arrays.

## Historical Benchmark Results

The following numbers are from the original May 2025 report for 100,000
integers. The full 36 measurements are in
[`results/historical_timings.csv`](results/historical_timings.csv).

| Algorithm | Random (ms) | Increasing (ms) | Decreasing (ms) |
| --- | ---: | ---: | ---: |
| Insertion Sort | 1608.352201 | 2.4694 | 5761.5082 |
| Merge Sort | 18.639599 | 15.6594 | 29.271 |
| Heap Sort | 14.7798 | 13.2343 | 18.6843 |
| Quick Sort | 16.568401 | 1237.0375 | 1295.6737 |

Original test machine: AMD Ryzen 5 5500U, 8 GB RAM, Windows 11 Home.

- Insertion Sort was fast for increasing inputs but substantially slower
  for large decreasing arrays.
- Merge Sort and Heap Sort scaled more consistently across input orders.
- Last-element-pivot Quick Sort showed substantial degradation on monotonic
  input, consistent with unbalanced partitions.

These are historical educational measurements, not results from the revised
driver. The original random inputs and repeated-trial or JVM warm-up protocol
are unavailable; timings should not be regarded as a controlled comparison.

## Getting Started

Requires JDK 11 or newer and no external dependencies (tested using Java 21).

```bash
javac -encoding UTF-8 -d out src/HW/*.java
java -cp out HW.Sorting
```

The console menu lets you select the input size, order and sorting algorithm.

To run the entire 36-case experiment:

```bash
java -cp out HW.Sorting --all
```

The results are printed to the terminal and sorted arrays are written into
`output/`. Custom input/output directories:

```bash
java -cp out HW.Sorting --all path/to/inputs path/to/outputs
```

Each input file must contain exactly the number of integers indicated by
its name, one per line. To reproduce the original course test, use authorized
copies of the original files with the same names in a separate directory.

## Verification

Run the small-array test suite after compilation:

```bash
javac -encoding UTF-8 -cp out -d out tests/SortChecks.java
java -cp out HW.SortChecks
```

The test suite checks empty arrays, single elements, repeated values,
negative integers, extreme values and 100 seeded random arrays against
Java's standard sort (420 individual algorithm checks).

All 36 full-size combinations also completed successfully on Java 21, with
outputs independently compared against the reference sort. The single-run
verification timings are in [`results/portfolio_smoke_timings.csv`](results/portfolio_smoke_timings.csv);
these are not controlled performance measurements and use replacement inputs.

## Repository Structure

```text
sorting-algorithm-benchmark/
├── src/HW/
│   ├── Sorting.java
│   ├── Sort_Type.java
│   ├── TextReader.java
│   └── TextWriter.java
├── data/
│   ├── 1K_random_input.txt
│   ├── 10K_random_input.txt
│   └── 100K_random_input.txt
├── results/
│   ├── historical_timings.csv
│   └── portfolio_smoke_timings.csv
├── tests/SortChecks.java
├── .gitignore
└── README.md
```

## Academic Context

Individual university assignment by **Taha Buğra Küçükenez**.

For this retrospective portfolio version, the original sorting algorithms
were retained except for the recursion-depth improvement to Quick Sort.
The repetitive console driver was consolidated, file validation and batch
execution were added, and output correctness is automatically checked.
The original report's measurements remain separate from new runs.
The course handout, compiled class files and original report are excluded.
