class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer,Integer> hash=new HashMap<>();
        for(int num=0;num<nums.length;num++){
            int complement=target-nums[num];
            if (hash.containsKey(complement)){
                return new int[] {hash.get(complement),num};
            }
            hash.put(nums[num],num);
        }
        return new int[] {};
    }
}