class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> mpp = new HashMap<>();
        int n = nums.length;
        for(int i=0; i<n; i++) {
            mpp.merge(nums[i], 1, Integer::sum);
            if(mpp.get(nums[i]) == 2) return true;
        }
        return false;
    }
}