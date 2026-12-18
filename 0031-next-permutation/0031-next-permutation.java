class Solution {
    public void nextPermutation(int[] nums) {

        int n = nums.length;
        int i = n - 2;

        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }

        if (i >= 0) {
            int j = n - 1;

            while (nums[j] <= nums[i]) {
                j--;
            }

            swap(nums, i, j);
        }

        reverse(nums, i + 1, n - 1);
    }

    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public void reverse(int[] nums, int start, int end) {
        while (start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }
}

   























































































//    Step 1: Find Breaking Point
// - Array ke right se left traverse karo.
// - Check karo nums[i] < nums[i+1].
// - Jahan condition true ho, wahi breaking point hai.
// Step 2: Find Next Greater Element
// - Breaking point ke right side se traverse karo.
// - Aisa element find karo jo breaking point se bada ho.
// - Right se pehla greater element choose karo.
// Step 3: Swap

// - Breaking point aur next greater element ko swap kar do.

// Step 4: Reverse

// - Breaking point ke baad ke saare elements reverse kar do.