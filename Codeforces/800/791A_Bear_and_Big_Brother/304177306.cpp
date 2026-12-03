// Codeforces: https://codeforces.com/contest/791/A
// Problem: Bear and Big Brother
// Submission: https://codeforces.com/contest/791/submission/304177306
// Language: C++17 (GCC 7-32)
// Submitted: 2025-02-02T20:01:29.000Z
// Rating: 800
#include <iostream>
using namespace std;

int main () {
    int limak, bob, counter=0;
    cin >> limak >> bob;
    while (limak <= bob)  {
        limak *=3;
        bob*=2;
        counter++;
    }
    cout << counter;
    return 0;
}
