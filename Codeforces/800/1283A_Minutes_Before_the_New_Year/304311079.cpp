// Codeforces: https://codeforces.com/contest/1283/A
// Problem: Minutes Before the New Year
// Submission: https://codeforces.com/contest/1283/submission/304311079
// Language: C++17 (GCC 7-32)
// Submitted: 2025-02-03T19:16:25.000Z
// Rating: 800
#include <iostream>
using namespace std;

int main () {
    int t,h,m;
    cin >> t;

    while (t>0) {
        cin >> h >> m;
        int current_minute = h*60 +m;
        cout << 1440 - current_minute << endl;
        t--;
    }
    return 0;
}
