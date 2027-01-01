class Solution {
    public int maxArea(int[] height) {
        int i = 0;
        int j = height.length - 1;
        int maxWater = 0;

        while(i < j){
            int wid = j - i;
            int he = Math.min(height[i], height[j]);
            int wat = he * wid;

            maxWater = Math.max(maxWater, wat);

            if (height[i] < height[j]) {
                i++;
            } else {
                j--;
            }
        }

        return maxWater;
    }
}