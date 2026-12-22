class Solution {
    public int lb(int[] nums, int target) {
        int n = nums.length - 1;
        int low = 0;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (nums[mid] >= target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }

        }
        return low;
    }

    public int up(int[] nums, int target) {
        int n = nums.length - 1;
        int low = 0;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (nums[mid] > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }

        }
        return high;
    }

    public int[] searchRange(int[] nums, int target) {
        int firstidx = lb(nums, target);
        int secondidx = up(nums, target);
        int first = 0;
        int second = 0;
        if (firstidx==nums.length||nums[firstidx] != target) {
            first = -1;
        } else {
            first = firstidx;
        }
        // send
        if (secondidx==-1||nums[secondidx] != target) {
            second = -1;
        } else {
            second = secondidx;
        }

        return new int[] { first, second };
    }
}
