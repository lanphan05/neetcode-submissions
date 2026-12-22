class Solution {
    public int[] dailyTemperatures (int[] temperatures) {
        Stack<Integer> stack = new Stack<>();
        int[] res = new int[temperatures.length];
        for(int today = 0; today < temperatures.length; today++) {
            while(!stack.isEmpty() && temperatures[today] > temperatures[stack.peek()]) {
                int waitingDay = stack.pop();
                res[waitingDay] = today - waitingDay;
            }
            stack.push(today);
        }
        return res;
    }
}
