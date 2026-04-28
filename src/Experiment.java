import java.util.Arrays;
public class Experiment {
    Sorter sorter = new Sorter();
    Searcher searcher = new Searcher();
    public long measureSortTime(int[] arr, String type) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        long start = System.nanoTime();
        if (type.equals("basic")) {
            sorter.basicSort(copy);
        } else {
            sorter.advancedSort(copy);
        }
        long end = System.nanoTime();
        return end - start;
    }

    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();
        searcher.search(arr, target);
        long end = System.nanoTime();
        return end - start;
    }

    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000};
        for (int size : sizes) {
            System.out.println("\n=== Размер: " + size + " ===");
            int[] randomArr = sorter.generateRandomArray(size);
            int[] sortedArr = Arrays.copyOf(randomArr, randomArr.length);
            sorter.basicSort(sortedArr);
            long basicTime = measureSortTime(randomArr, "basic");
            long advancedTime = measureSortTime(randomArr, "advanced");
            System.out.println("Basic Sort time: " + basicTime + " ns");
            System.out.println("Advanced Sort time: " + advancedTime + " ns");
            int target = sortedArr[size / 2];
            long searchTime = measureSearchTime(sortedArr, target);
            System.out.println("Search time: " + searchTime + " ns");
        }
    }
}