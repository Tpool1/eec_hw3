# Energy comparison

Each source file contains the same four programs, selected by an argument:

| Argument | Workload |
| --- | --- |
| `matrix` | 400 × 400 integer matrices, i-j-k triple loop |
| `quick` | Three-way recursive quicksort of 2,000,000 integers |
| `merge` | Recursive mergesort of 2,000,000 integers |
| `fib` | Plain recursive fib(35) |

All versions use the same matrix inputs and seeded 32-bit linear congruential generator for the sorts. They print a result checksum, and both sorts check that the result is ordered. An optional second argument changes the input size for small checks.