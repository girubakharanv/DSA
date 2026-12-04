class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       if (strs.length==0){
            return new ArrayList();
        }
        HashMap<String,List> hash=new HashMap<>();
        int[] count=new int[26];
        for(String str:strs){
            Arrays.fill(count,0);
            for(char c:str.toCharArray()){
                count[c-'a']++;
            }
            StringBuffer sb=new StringBuffer("");
            for(int i=0;i<26;i++){
                sb.append("#");
                sb.append(count[i]);
            }
            /*System.out.println(sb);*/
            String key=sb.toString();
            /*System.out.println(key);*/
            if(!hash.containsKey(key)){
                hash.put(key,new ArrayList());
            }
            hash.get(key).add(str);
        }
        return new ArrayList(hash.values());
    }
}