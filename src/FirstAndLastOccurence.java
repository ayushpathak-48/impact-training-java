public class FirstAndLastOccurence {
    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 7;
        int[] ans = {-1, -1};
        int low = 0;
        int high = nums.length - 1;
        boolean isFound = false;

        if ((nums.length == 1 && nums[0] == target))
        {
            ans[0] = 0;
            ans[1] = 0;
        }

        if ((nums.length == 2 && nums[0] == target && nums[1] == target)) {
            ans[0] = 0;
            ans[1] = 1;
        }

        while (low <= high) {
            int mid = (low + high) / 2;
            if (nums[mid] == target) {
                isFound = true;
                low = mid;
                high = mid;

                while (low >= 0 && nums[low] == target)
                    low--;
                while (high < nums.length && nums[high] == target)
                    high++;
                break;
            } else if (nums[mid] < target)
                low = mid + 1;
            else
                high = mid - 1;
        }
        System.out.println("First occurence of target " + target + " in nums is " + ans[0]);
        System.out.println("Last occurence of target " + target + " in nums is " + ans[1]);
    }
}
