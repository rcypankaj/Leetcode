/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        // for (int i = 1; i <= n; i++) {
        //     if (this.isBadVersion(i)) return i;
        // }
        int si = 1, ei = n;
        while (si <= ei) {
            int mid = si +(ei -si)/2;
            boolean isMidBadVersion = this.isBadVersion(mid);
            if (isMidBadVersion) {
                if (mid == 1 || !this.isBadVersion(mid-1)) return mid;
                else {
                    ei = mid-1;
                }
            } else {
                si = mid+1;
            }
        }
        return -1;
    }
}