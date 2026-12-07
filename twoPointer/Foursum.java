
import java.util.*;

class Foursum {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                int l = j + 1;
                int k = n - 1;

                while (l < k) {
                    long sum = (long) nums[i] + nums[j]
                             + nums[l] + nums[k];

                    if (sum == target) {
                        List<Integer> subans = new ArrayList<>();

                        subans.add(nums[i]);
                        subans.add(nums[j]);
                        subans.add(nums[l]);
                        subans.add(nums[k]);

                        ans.add(subans);

                        l++;
                        k--;

                        while (l < k && nums[l] == nums[l - 1]) l++;
                        while (l < k && nums[k] == nums[k + 1]) k--;
                    }
                    else if (sum > target) {
                        k--;
                    }
                    else {
                        l++;
                    }
                }
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {-1, 20, 5, 2, 50, 0, 0, 1, -1, 20};

        Foursum obj = new Foursum();

        System.out.println(obj.fourSum(nums, 5));
    }
}
