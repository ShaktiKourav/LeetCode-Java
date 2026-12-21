class Solution {
    public int threeSumClosest(int[] nums, int target) {
           List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        int resultSum = nums[0]+nums[1]+nums[2];
        int minDiff = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == target) {
                   return target;
                }
               if (sum < target) {
                    left++;
                }
                else {
                    right--;
                }
                int diffTarget = Math.abs(sum-target);
                if(diffTarget < minDiff){
                    resultSum = sum;
                    minDiff = diffTarget;
                }
            }
        }
        return resultSum;
    }
}