// Codeforces: https://codeforces.com/contest/263/A
// Problem: Beautiful Matrix
// Submission: https://codeforces.com/contest/263/submission/303888442
// Language: C++17 (GCC 7-32)
// Submitted: 2025-02-01T08:27:06.000Z
// Rating: 800
#include <iostream>
using namespace std;

int main()
{
    int ara[5][5];

    for (int i = 0; i < 5; i++)
    {
        for (int j = 0; j < 5; j++)
        {
            cin >> ara[i][j];
        }
    }
    int m,n;
    for (int i = 0; i < 5; i++)
    {
        for (int j = 0; j < 5; j++)
        {
            if (ara[i][j] !=0) {
                m=i;
                n=j;
                break;
            }
        }
    }

    cout << abs(m-2) + abs (n-2);
    return 0;
}
