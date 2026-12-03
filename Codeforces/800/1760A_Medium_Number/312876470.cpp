// Codeforces: https://codeforces.com/contest/1760/A
// Problem: Medium Number
// Submission: https://codeforces.com/contest/1760/submission/312876470
// Language: C++17 (GCC 7-32)
// Submitted: 2025-03-29T04:02:14.000Z
// Rating: 800
#include <iostream>
#include <algorithm>
using namespace std;

int main () {
    int n;
    int ara[3];
    cin >>n;

    while (n>0) {
        for (int i=0; i<3; i++)
            cin >> ara[i];
        sort(ara, ara+3);
        cout << ara[1] << endl;
        n--;
    }

    return 0;
}
