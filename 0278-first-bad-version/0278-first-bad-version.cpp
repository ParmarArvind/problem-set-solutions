// The API isBadVersion is defined for you.
// bool isBadVersion(int version);

class Solution {
public:
    int firstBadVersion(int n) {
        int left=1;
        int right=n;
        int result=1;
        while(left<=right)
        {
            int curr=left + (right-left)/2;
            bool isBad=isBadVersion(curr);
            if(isBad==true) {
                result=curr;
                right=curr-1;
            }
            else {
                left=curr+1;
            }
        } 

        return result;
    }
};