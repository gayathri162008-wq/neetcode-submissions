class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int i =0;
        int j = n-1;
        int maximum=0;
        while(i<j){
            int area=(j-i)* Math.min(heights[i],heights[j]);
            if(heights[i]<heights[j]){
                i++;
            }
            else{
                j--;
            }
            if(area>maximum){
                maximum=area;
            }
        }
        return maximum;
    }
}
