class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i=0,n=s.length()-1;
        int maxLen=0;
        Set<Character> set=new HashSet<>();
        for(int r=0;r<s.length();r++){
            while(set.contains(s.charAt(r))){
                set.remove(s.charAt(i));
                i++;
            }
            set.add(s.charAt(r));
            maxLen=Math.max(maxLen,r-i+1);
            
        }
        return maxLen;
    }
}
