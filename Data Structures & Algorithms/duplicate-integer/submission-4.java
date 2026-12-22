class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> mpp = new HashMap<>();
        int n = nums.length;
        for(int i=0; i<n; i++) {
            if(mpp.containsKey(nums[i])) {
                mpp.put(nums[i], mpp.get(nums[i])+1);
            }else{
                mpp.put(nums[i], 1);
            }
            if(mpp.get(nums[i]) == 2) return true;
        }
        return false;
    }
}