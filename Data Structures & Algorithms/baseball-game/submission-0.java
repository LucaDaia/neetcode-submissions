class Solution {
    public int calPoints(String[] operations) {
        
        Stack<Integer> record = new Stack<>();
        
        for(String s: operations) {
            switch(s) {
                case "+":
                    int op1 = record.pop();
                    int op2 = record.pop();
                    record.push(op2);
                    record.push(op1);
                    record.push(op1 + op2);
                    break;
                
                case "D":
                    record.push(record.peek() * 2);
                    break;

                case "C":
                    record.pop();
                    break;
                
                default:
                    record.push(Integer.valueOf(s));
                    break;
            }
        }

        int res = 0;
        while(!record.isEmpty()) {
            res+=record.pop();
        }

        return res;
    }
}