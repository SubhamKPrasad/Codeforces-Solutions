#include <stdio.h>
int main()
{
    int t;
     scanf("%d", &t);
    while (t-- > 0)
    {   
        int n;
         scanf("%d", &n);
        int k;
         scanf("%d", &k);
        int sum = ((n + k - 1) / k) * k;
        int ans = (sum + n - 1) / n;
        printf("%d\n", ans);
    }
    return 0;
}