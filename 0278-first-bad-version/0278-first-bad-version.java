/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left=1;
        int right=n;
        int result=1;
        while(left<=right)
        {
            int curr=left + (right-left)/2;
            boolean isBad=isBadVersion(curr);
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
}