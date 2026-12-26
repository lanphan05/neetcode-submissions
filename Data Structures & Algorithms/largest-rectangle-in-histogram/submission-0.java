class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] leftMost = new int[n];
        int[] rightMost = new int[n];
        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < heights.length; i++) {
            leftMost[i] = -1; 
            while(!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            if(!stack.isEmpty()) {
                leftMost[i] = stack.peek();
            }
            stack.push(i);
        }

        stack.clear();
        for(int i = n - 1; i >= 0; i--) {
            rightMost[i] = n;
            while(!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            if(!stack.isEmpty()) {
                rightMost[i] = stack.peek();
            }
            stack.push(i);
        }

        int maxArea = 0;
        for(int i = 0; i < n; i++) {
            int width = rightMost[i] - leftMost[i] - 1; 
            int area = width * heights[i];
            if(area > maxArea) {
                maxArea = area; 
            }
        }
        return maxArea; 
    }
}
