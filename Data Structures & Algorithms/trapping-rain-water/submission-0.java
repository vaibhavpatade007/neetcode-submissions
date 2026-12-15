class Solution {
    public int trap(int[] height) {
        if (height==null || height.length==0) return 0;
        int left = 0;
        int right = height.length-1;
        int lefMax = height[left];
        int rightMax = height[right];
        int res = 0;
        while (left < right){
            if (lefMax < rightMax){
                left++;
                lefMax = Math.max(lefMax, height[left]);
                res += lefMax - height[left];
            }else {
                right--;
                rightMax = Math.max(rightMax, height[right]);
                res += rightMax - height[right];
            }
        }
        return res;
    }
}
