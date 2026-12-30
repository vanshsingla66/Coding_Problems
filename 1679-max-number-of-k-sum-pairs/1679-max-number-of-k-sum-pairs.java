class Solution {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int left = 0;
        int right = nums.length-1;
        int count = 0;

        while(left<right){
            int t = nums[left]+nums[right];
            if(t==k){
                count++;
                left++;
                right--;
            }
            else if(t<k){
                left++;
            }
            else{
                right--;
            }
        }
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna