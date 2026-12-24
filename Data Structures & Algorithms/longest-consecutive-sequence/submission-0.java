class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> intSet=new HashSet<>();
        int maxLen=0;
        for(int i=0;i<nums.length;i++){
            intSet.add(nums[i]);
        }
        for(int i:intSet){
            if(!intSet.contains(i-1)){
                int length=1;
                while(intSet.contains(i+length)){
                    length++;
                }
                maxLen=Math.max(maxLen, length);
            }
        }
        return maxLen;
    }
}
