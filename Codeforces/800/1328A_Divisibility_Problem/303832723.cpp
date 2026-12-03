// Codeforces: https://codeforces.com/contest/1328/A
// Problem: Divisibility Problem
// Submission: https://codeforces.com/contest/1328/submission/303832723
// Language: C++17 (GCC 7-32)
// Submitted: 2025-01-31T19:27:26.000Z
// Rating: 800

// Online C++ Compiler - Build, Compile and Run your C++ programs online in your favorite browser

#include<iostream>

using namespace std;

int minMoves (int a, int b) {
    if (a%b ==0)
        return 0;
    return b- (a%b);
}

int main()
{
    int t, a,b;
    cin>>t;
    
    while (t>0) {
        cin >> a >>b;
        cout << minMoves (a,b) << endl;
        t--;
    }
    return 0;
}
