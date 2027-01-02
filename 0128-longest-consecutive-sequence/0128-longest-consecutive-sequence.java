import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        int max = 0;

        for (int i = 0; i < nums.length; i++) {

            int num = nums[i];

            if (set.contains(num) && !set.contains(num - 1)) {

                int count = 1;
                set.remove(num);

                while (set.contains(num + 1)) {
                    num++;
                    count++;
                    set.remove(num);
                }

                max = Math.max(max, count);
            }
        }

        return max;
    }
}