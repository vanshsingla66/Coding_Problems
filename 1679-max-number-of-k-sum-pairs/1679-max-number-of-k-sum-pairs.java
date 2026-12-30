class Solution {
    public int maxOperations(int[] nums, int k) {
        HashMap<Integer,Integer> hs = new HashMap<>();
        int count = 0;
        for(int i=0;i<nums.length;i++){
            int need = k-nums[i];
            if(hs.containsKey(need) && hs.get(need)>0){
                count++;

                hs.put(need, hs.get(need)-1);
            }
            else{
                hs.put(nums[i],hs.getOrDefault(nums[i],0)+1);
            }
        }
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna