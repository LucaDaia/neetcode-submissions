class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> nums = new Stack<>();

        for (String s : tokens) {
            int a;
            int b;
            switch (s) {
                case "+":
                     a = Integer.valueOf(nums.pop());
                     b = Integer.valueOf(nums.pop());
                    nums.push(a + b);
                    break;
                case "*":
                     a = Integer.valueOf(nums.pop());
                     b = Integer.valueOf(nums.pop());
                    nums.push(a * b);
                    break;
                case "-":
                     a = Integer.valueOf(nums.pop());
                     b = Integer.valueOf(nums.pop());
                    nums.push(b - a);
                    break;
                case "/":
                     a = Integer.valueOf(nums.pop());
                     b = Integer.valueOf(nums.pop());
                    nums.push(b / a);
                    break;
                default:
                    nums.push(Integer.valueOf(s));
                    break;
            }
        }

        return nums.pop();
    }
}
