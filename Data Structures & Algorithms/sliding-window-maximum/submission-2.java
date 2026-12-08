class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] res = new int[nums.length - k + 1];

        PriorityQueue<Pair<Integer, Integer>> q = 
        new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

        for(int i = 0; i<k-1;i++) {
            q.offer(new Pair(i, nums[i]));
        }

        int resIndex = 0;
        int l = 0;
        for(int r=k-1;r<nums.length; r++) {
            q.offer(new Pair(r, nums[r]));
            while(q.peek().getKey() < l || q.peek().getKey() > r) {
                q.poll();
            }
            res[resIndex++] = q.peek().getValue();
            l++;
        }

        return res;
    }
}
