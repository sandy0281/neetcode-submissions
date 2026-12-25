class Solution {
    public int maxArea(int[] heights) {
        int maxArea=1;
        int l=0,r=heights.length-1;
        if(r==1)
            return Math.min(heights[l],heights[r]);
        while(l<r){
            int area=(r-l)*Math.min(heights[l],heights[r]);
            maxArea=Math.max(maxArea, area);
            if(heights[l]<heights[r]){
                l++;
            }else{
                r--;
            } 
        }
        return maxArea;
    }
}
