// Codeforces: https://codeforces.com/contest/467/A
// Problem: George and Accommodation
// Submission: https://codeforces.com/contest/467/submission/303552106
// Language: C++17 (GCC 7-32)
// Submitted: 2025-01-29T17:28:46.000Z
// Rating: 800
#include <iostream>
using namespace std;

int main () {
    int pi,qi,t;
    int counter=0;
    cin >>t;
    while (t>0) {
        cin>> pi >> qi;
        if (pi<qi && qi-pi>=2)
            counter++;
        t--;
    }
    cout << counter;
    return 0;
}
