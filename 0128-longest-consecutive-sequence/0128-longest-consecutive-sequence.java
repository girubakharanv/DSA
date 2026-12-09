class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length==0){
            return 0;
        }
        HashSet<Integer> hash=new HashSet<>();
        for(int num:nums){
            hash.add(num);
        }
        int longest_seq=1;
        for(int i:hash){
            if(hash.contains(i-1)){
                continue;
            }else{
                int currentelement=i;
                int current_sequence=1;
                while(hash.contains(currentelement+1)){
                    currentelement++;
                    current_sequence++;
                }
                longest_seq=Math.max(longest_seq,current_sequence);
            }

        }
        return longest_seq;
    }
}