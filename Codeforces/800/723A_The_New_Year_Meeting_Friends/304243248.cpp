// Codeforces: https://codeforces.com/contest/723/A
// Problem: The New Year: Meeting Friends
// Submission: https://codeforces.com/contest/723/submission/304243248
// Language: C++17 (GCC 7-32)
// Submitted: 2025-02-03T11:55:44.000Z
// Rating: 800
#include <iostream>
#include <algorithm>
using namespace std;

int main () {

    int ara[3];

    for (int i=0; i<3; i++) {
        cin >> ara[i];
    }
    int n = sizeof(ara) / sizeof(ara[0]);
    sort (ara, ara+n);
    cout << abs(ara[0] - ara[1]) + abs (ara[1] - ara[2]);
    return 0;
}
