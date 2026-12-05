import sys


def matrix(n):
    a = [[(i + j) % 10 for j in range(n)] for i in range(n)]
    b = [[(i * 2 + j) % 10 for j in range(n)] for i in range(n)]
    c = [[0 for _ in range(n)] for _ in range(n)]
    for i in range(n):
        for j in range(n):
            for k in range(n):
                c[i][j] += a[i][k] * b[k][j]
    return sum(sum(row) for row in c)


def random_array(n):
    state = 1
    a = []
    for _ in range(n):
        state = (state * 1664525 + 1013904223) & 0xffffffff
        a.append(state % 1000000)
    return a


def quicksort(a, lo, hi):
    if lo >= hi:
        return
    pivot = a[(lo + hi) // 2]
    lt, i, gt = lo, lo, hi
    while i <= gt:
        if a[i] < pivot:
            a[lt], a[i] = a[i], a[lt]
            lt += 1
            i += 1
        elif a[i] > pivot:
            a[i], a[gt] = a[gt], a[i]
            gt -= 1
        else:
            i += 1
    quicksort(a, lo, lt - 1)
    quicksort(a, gt + 1, hi)


def mergesort(a, temp, lo, hi):
    if hi - lo <= 1:
        return
    mid = (lo + hi) // 2
    mergesort(a, temp, lo, mid)
    mergesort(a, temp, mid, hi)
    i, j = lo, mid
    for k in range(lo, hi):
        if i < mid and (j >= hi or a[i] <= a[j]):
            temp[k] = a[i]
            i += 1
        else:
            temp[k] = a[j]
            j += 1
    for k in range(lo, hi):
        a[k] = temp[k]


def fib(n):
    if n < 2:
        return n
    return fib(n - 1) + fib(n - 2)


def main():
    task = sys.argv[1]
    n = int(sys.argv[2]) if len(sys.argv) > 2 else (400 if task == 'matrix' else 35 if task == 'fib' else 2000000)
    if n < 0:
        raise ValueError('size must be nonnegative')
    if task == 'matrix':
        result = matrix(n)
    elif task == 'fib':
        result = fib(n)
    elif task in ('quick', 'merge'):
        a = random_array(n)
        if task == 'quick':
            quicksort(a, 0, n - 1)
        else:
            mergesort(a, [0] * n, 0, n)
        assert all(a[i - 1] <= a[i] for i in range(1, n))
        result = sum((i + 1) * a[i] for i in range(n))
    else:
        raise ValueError('expected matrix, quick, merge, or fib')
    print(result)


if __name__ == '__main__':
    main()
