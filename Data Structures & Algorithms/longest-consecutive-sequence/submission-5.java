class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0) {
            return 0;
        }
        Arrays.sort(nums);
        int i = 0, res = 0, curr = nums[i], streak = 0;
        while(i < nums.length) {
            if(curr != nums[i]){
                curr = nums[i];
                streak = 0;
            }
            while(i < nums.length && curr == nums[i]){
                i++;
            }
            curr++;
            streak++;
            res = Math.max(res, streak);
        }
        return res;
    }
}
