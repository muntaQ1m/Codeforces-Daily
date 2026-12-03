// Codeforces: https://codeforces.com/contest/677/A
// Problem: Vanya and Fence
// Submission: https://codeforces.com/contest/677/submission/303549870
// Language: C++17 (GCC 7-32)
// Submitted: 2025-01-29T17:15:38.000Z
// Rating: 800
#include <iostream>
using namespace std;

int main () {
    int n, h, sum=0;
    cin >> n >>h;
    int ara[n];

    for (int i=0; i<n; i++) {
        cin>> ara[i];
    }

    for (int i=0; i<n; i++) {
        if (ara[i] >h)
            sum+=2;
        else if (ara[i] <=h)
            sum+=1;
    }
    cout << sum;
    return 0;

}
