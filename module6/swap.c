#include <stdio.h>

/* Swaps the values stored at the two addresses.
 * Works because it receives pointers (addresses), so it changes
 * the caller's actual variables. */
void swap(int *a, int *b) {
    int temp = *a;
    *a = *b;
    *b = temp;
}

/* Deliberately broken: this does NOT swap the caller's variables.
 * C passes arguments by value, so the function receives copies of the
 * numbers, not their addresses. It swaps its own copies, and those
 * copies disappear when the function returns. The originals in main
 * are never touched. */
void broken_swap(int a, int b) {
    int temp = a;
    a = b;
    b = temp;
}

int main(void) {
    int x = 10;
    int y = 20;

    /* Program B: swap with pointers */
    printf("Before swap: x = %d, y = %d\n", x, y);
    swap(&x, &y);
    printf("After swap:  x = %d, y = %d\n", x, y);

    /* Step 7: deliberate test without pointers */
    int p = 10;
    int q = 20;

    printf("\nBefore broken_swap: p = %d, q = %d\n", p, q);
    broken_swap(p, q);
    printf("After broken_swap:  p = %d, q = %d  (unchanged: only copies were swapped)\n", p, q);

    return 0;
}
