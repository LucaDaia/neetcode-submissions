class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < asteroids.length; i++) {
            int curr = asteroids[i];
            boolean alive = true;
            while (!stack.isEmpty() && (stack.peek() > 0 && curr < 0)) {
                if (Math.abs(curr) > Math.abs(stack.peek())) {
                    stack.pop();
                } else if(Math.abs(curr) == Math.abs(stack.peek())){
                    alive = false;
                    stack.pop();
                    break;
                } else {
                    alive = false;
                    break;
                }
            }
            if(alive == true) stack.push(curr);
        }

        int[] res = new int[stack.size()];
        int index = res.length - 1;
        while(!stack.isEmpty()) {
            res[index--] = stack.pop();
        }

        return res;
    }
}