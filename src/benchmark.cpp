#include <cstdint>
#include <iostream>
#include <stdexcept>
#include <string>
#include <vector>
using namespace std;

long long matrix(int n) {
    vector<vector<int>> a(n, vector<int>(n)), b(n, vector<int>(n)), c(n, vector<int>(n));
    for (int i = 0; i < n; ++i)
        for (int j = 0; j < n; ++j) {
            a[i][j] = (i + j) % 10;
            b[i][j] = (i * 2 + j) % 10;
        }
    for (int i = 0; i < n; ++i)
        for (int j = 0; j < n; ++j)
            for (int k = 0; k < n; ++k)
                c[i][j] += a[i][k] * b[k][j];
    long long result = 0;
    for (int i = 0; i < n; ++i)
        for (int j = 0; j < n; ++j) result += c[i][j];
    return result;
}

vector<int> random_array(int n) {
    uint32_t state = 1;
    vector<int> a(n);
    for (int i = 0; i < n; ++i) {
        state = state * 1664525u + 1013904223u;
        a[i] = state % 1000000;
    }
    return a;
}

void quicksort(vector<int>& a, int lo, int hi) {
    if (lo >= hi) return;
    int pivot = a[lo + (hi - lo) / 2], lt = lo, i = lo, gt = hi;
    while (i <= gt) {
        if (a[i] < pivot) {
            swap(a[lt], a[i]); ++lt; ++i;
        } else if (a[i] > pivot) {
            swap(a[i], a[gt]); --gt;
        } else ++i;
    }
    quicksort(a, lo, lt - 1);
    quicksort(a, gt + 1, hi);
}

void mergesort(vector<int>& a, vector<int>& temp, int lo, int hi) {
    if (hi - lo <= 1) return;
    int mid = lo + (hi - lo) / 2;
    mergesort(a, temp, lo, mid);
    mergesort(a, temp, mid, hi);
    int i = lo, j = mid;
    for (int k = lo; k < hi; ++k) {
        if (i < mid && (j >= hi || a[i] <= a[j])) temp[k] = a[i++];
        else temp[k] = a[j++];
    }
    for (int k = lo; k < hi; ++k) a[k] = temp[k];
}

long long fib(int n) {
    if (n < 2) return n;
    return fib(n - 1) + fib(n - 2);
}

int main(int argc, char** argv) {
    if (argc < 2) throw invalid_argument("expected matrix, quick, merge, or fib");
    string task = argv[1];
    int n = argc > 2 ? stoi(argv[2]) : task == "matrix" ? 400 : task == "fib" ? 35 : 2000000;
    if (n < 0) throw invalid_argument("size must be nonnegative");
    long long result = 0;
    if (task == "matrix") result = matrix(n);
    else if (task == "fib") result = fib(n);
    else if (task == "quick" || task == "merge") {
        vector<int> a = random_array(n);
        if (task == "quick") quicksort(a, 0, n - 1);
        else { vector<int> temp(n); mergesort(a, temp, 0, n); }
        for (int i = 0; i < n; ++i) {
            if (i && a[i - 1] > a[i]) throw runtime_error("array is not sorted");
            result += (long long)(i + 1) * a[i];
        }
    } else throw invalid_argument("expected matrix, quick, merge, or fib");
    cout << result << '\n';
}
