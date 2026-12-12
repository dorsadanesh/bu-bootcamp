#include <stdio.h>

/* Prints the sum and product of two integers */
void print_math(int a, int b) {
    printf("Sum:     %d\n", a + b);
    printf("Product: %d\n", a * b);
}

int main(void) {
    int first, second;

    printf("Enter first number:  ");
    if (scanf("%d", &first) != 1) {
        printf("Invalid input: please enter an integer.\n");
        return 1;
    }

    printf("Enter second number: ");
    if (scanf("%d", &second) != 1) {
        printf("Invalid input: please enter an integer.\n");
        return 1;
    }

    print_math(first, second);

    return 0;
}
