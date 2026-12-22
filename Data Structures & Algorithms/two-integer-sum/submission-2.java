class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map=new HashMap<>();
        int a=0,b=0;
        for(int i=0;i<nums.length;i++){
            int diff=target-nums[i];
            if(!map.containsKey(diff)){
                map.put(nums[i],i);
            }else{
                a=i;
                b=map.get(diff);
                return new int[]{b,a};
            }
        }
        return new int[]{-1,-1};
    }
}
