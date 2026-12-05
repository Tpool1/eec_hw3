public class Benchmark {
    static long matrix(int n) {
        int[][] a = new int[n][n], b = new int[n][n], c = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                a[i][j] = (i + j) % 10;
                b[i][j] = (i * 2 + j) % 10;
            }
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                for (int k = 0; k < n; k++)
                    c[i][j] += a[i][k] * b[k][j];
        long result = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) result += c[i][j];
        return result;
    }

    static int[] randomArray(int n) {
        long state = 1;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            state = (state * 1664525 + 1013904223) & 0xffffffffL;
            a[i] = (int)(state % 1000000);
        }
        return a;
    }

    static void quicksort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int pivot = a[lo + (hi - lo) / 2], lt = lo, i = lo, gt = hi;
        while (i <= gt) {
            if (a[i] < pivot) {
                int t = a[lt]; a[lt] = a[i]; a[i] = t; lt++; i++;
            } else if (a[i] > pivot) {
                int t = a[i]; a[i] = a[gt]; a[gt] = t; gt--;
            } else i++;
        }
        quicksort(a, lo, lt - 1);
        quicksort(a, gt + 1, hi);
    }

    static void mergesort(int[] a, int[] temp, int lo, int hi) {
        if (hi - lo <= 1) return;
        int mid = lo + (hi - lo) / 2;
        mergesort(a, temp, lo, mid);
        mergesort(a, temp, mid, hi);
        int i = lo, j = mid;
        for (int k = lo; k < hi; k++) {
            if (i < mid && (j >= hi || a[i] <= a[j])) temp[k] = a[i++];
            else temp[k] = a[j++];
        }
        for (int k = lo; k < hi; k++) a[k] = temp[k];
    }

    static long fib(int n) {
        if (n < 2) return n;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        if (args.length == 0) throw new IllegalArgumentException("expected matrix, quick, merge, or fib");
        String task = args[0];
        int n = args.length > 1 ? Integer.parseInt(args[1]) : task.equals("matrix") ? 400 : task.equals("fib") ? 35 : 2000000;
        if (n < 0) throw new IllegalArgumentException("size must be nonnegative");
        long result = 0;
        if (task.equals("matrix")) result = matrix(n);
        else if (task.equals("fib")) result = fib(n);
        else if (task.equals("quick") || task.equals("merge")) {
            int[] a = randomArray(n);
            if (task.equals("quick")) quicksort(a, 0, n - 1);
            else mergesort(a, new int[n], 0, n);
            for (int i = 0; i < n; i++) {
                if (i > 0 && a[i - 1] > a[i]) throw new IllegalStateException("array is not sorted");
                result += (long)(i + 1) * a[i];
            }
        } else throw new IllegalArgumentException("expected matrix, quick, merge, or fib");
        System.out.println(result);
    }
}
