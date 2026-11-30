class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<int[]> stack = new ArrayDeque<>();
        int maxArea = 0;
        for (int i = 0; i < heights.length; i++) {
            int start = i;
            while (!stack.isEmpty() && stack.peek()[0] > heights[i]) {
                int[] top = stack.pop();
                int width = i - top[1];
                maxArea = Math.max(maxArea, (top[0] * width));
                start = top[1];
            }
            stack.push(new int[] {heights[i], start});
        }
        int n = heights.length;
        while (!stack.isEmpty()) {
            int[] top = stack.pop();
            int width = n - top[1];
            maxArea = Math.max(maxArea, (top[0] * width));
        }
        return maxArea;
    }
}
