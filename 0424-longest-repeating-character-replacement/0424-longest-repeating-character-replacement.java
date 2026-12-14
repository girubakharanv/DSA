class Solution {
    public int characterReplacement(String s, int k) {
        int[] occurance=new int[26];
        int left=0,right=0;
        int max_occurance=0;
        int ans=0;
        for(right=0;right<s.length();right++){
            max_occurance=Math.max(max_occurance,++occurance[s.charAt(right)-'A']);
            if(right-left+1-max_occurance>k){
                
                occurance[s.charAt(left)-'A']--;
                left++;
            }
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }
}