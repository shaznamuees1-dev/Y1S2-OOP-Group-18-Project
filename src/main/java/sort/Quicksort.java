package sort;

public class Quicksort {

    private double[] sortArray;
    private String[] secondaryArray;

    public Quicksort(double[] sortArray, String[] secondaryArray) {

        this.sortArray = sortArray;
        this.secondaryArray = secondaryArray;

    }

    public int partition(int p, int r) {

        double x = sortArray[r];
        int i = p - 1;

        for (int j = p; j <= (r - 1); j++) {

            if (sortArray[j] <= x) {

                i = i + 1;

                swap(i, j);
                secondarySwap(i, j);

            }

        }

        swap((i + 1), r);
        secondarySwap((i + 1), r);

        return (i + 1);

    }

    public void quicksort() {

        quicksort(0, (sortArray.length - 1));

    }

    private void quicksort(int p, int r) {

        if (p < r) {

            int q = partition(p, r);
            quicksort(p, (q - 1));
            quicksort((q + 1), r);

        }

    }

    public void printArray() {

        for (int i = 0; i < sortArray.length; i++) {
            System.out.println(secondaryArray[i] + " - " + sortArray[i]);
        }

    }

    private void swap(int a, int b) {

        double temp = sortArray[a];
        sortArray[a] = sortArray[b];
        sortArray[b] = temp;

    }

    private void secondarySwap(int a, int b) {

        String temp = secondaryArray[a];
        secondaryArray[a] = secondaryArray[b];
        secondaryArray[b] = temp;

    }

    public double[] getSortArray() {
        return sortArray;
    }

    public String[] getSecondaryArray() {
        return secondaryArray;
    }

}
