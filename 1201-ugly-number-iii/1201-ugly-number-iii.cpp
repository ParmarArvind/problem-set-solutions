
class Solution {
public:
    int nthUglyNumber(int n, int a, int b, int c) {

        long long left = min({a, b, c});
        long long right = left * n;

        long long A = min({a, b, c});
        long long C = max({a, b, c});

        long long B = max(min(a, b), min(max(a, b), c));

        long long AB = (A / gcd(A, B)) * B;
        long long BC = (B / gcd(B, C)) * C;
        long long AC = (A / gcd(A, C)) * C;

        long long ABC = (AB / gcd(AB, C)) * C;

        long long result = INT_MAX;

        while (left <= right) {

            long long mid = left + (right - left) / 2;

            long long count = (mid / A) + (mid / B) + (mid / C);

            count = count - (mid / AB) - (mid / BC) - (mid / AC);

            count = count + (mid / ABC);
            // cout << "mid = " << mid << ", count = " << count << endl;
            if (count >= n) {
                result = mid;
                right = mid - 1;
            }
            else {
                left = mid + 1;
            }
        }

        return result;
    }
};
