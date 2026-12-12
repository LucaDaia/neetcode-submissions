class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<>();
        int[] res = new int[temperatures.length];

        for(int i=0;i<temperatures.length;i++) {

            while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int temp = stack.pop();
                res[temp] = i - temp;
            }

            stack.push(i);
        }

        while(!stack.isEmpty()) {
            res[stack.pop()] = 0;
        }

        return res;
    }
}
