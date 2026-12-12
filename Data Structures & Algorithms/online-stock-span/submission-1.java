class StockSpanner {
    Stack<Pair<Integer, Integer>> history = new Stack<>();

    public StockSpanner() {}

    public int next(int price) {
        if (history.isEmpty()) {
            history.push(new Pair(price, 1));
            return 1;
        }

        int span = 1;

        while (!history.isEmpty() && price >= history.peek().getKey()) {
            span += history.peek().getValue();
            history.pop();
        }

        history.push(new Pair(price, span));

        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */