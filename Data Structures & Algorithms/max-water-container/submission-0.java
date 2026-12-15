class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length-1;
        int res_area = 0;
        while (left<right){
            int area = Math.min(heights[left], heights[right])* (right-left);
            res_area = Math.max(res_area, area);
            if (heights[left] <= heights[right]){
                left++;
            }else {
                right--;
            }
        }
        return res_area;
    }
}
