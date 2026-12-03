// Codeforces: https://codeforces.com/contest/105572/A
// Problem: Джим Хокинс
// Submission: https://codeforces.com/contest/105572/submission/300890667
// Language: C++17 (GCC 7-32)
// Submitted: 2025-01-13T18:43:50.000Z
#include <bits/stdc++.h>
using namespace std;

int main () {
    int a, b;
    cin >> a >> b;
    int result = max(0, b - max(a, 1) + 1) * (b - a + 1);
    cout << result;
    return 0;
}
