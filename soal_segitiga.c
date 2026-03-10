#include <stdio.h>

void segitiga(int a, int b, int c) {
    if (a <= 0 || b <= 0 || c <= 0) {
        printf("TIDAK ADA SEGITIGA");
        return;
        
    }
    if (c >= a + b) {
        printf("TIDAK ADA SEGITIGA");
        return;
    }
    
    // Cek jenis segitiga
    if (a == b && b == c) {
        printf("SEGITIGA SAMA SISI");
    }
    else if (a == b || b == c || a == c) {
        printf("SEGITIGA SAMA KAKI");
    }
    else if (c *c == a * a + b * b) {
        printf("SEGITIGA SIKU-SIKU");
    }
    else {
        printf("SEGITIGA BEBAS");
    }
}

int main() {
    int a, b, c;
    
    printf("Masukkan 3 bilangan bulat (a b c): ");
    scanf("%d %d %d", &a, &b, &c);
    
    segitiga(a, b, c);
    
    return 0;
}