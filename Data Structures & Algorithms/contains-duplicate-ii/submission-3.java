class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> window = new HashSet<>();

        if(k==0) return false;

        for(int i=0;i<k;i++) {
            if(window.contains(nums[i])) return true;
            window.add(nums[i]);
        }

        int l = 0;
        for(int r=k;r<nums.length;r++) {
            if(window.contains(nums[r])) return true;
            window.remove(nums[l]);
            window.add(nums[r]);
            l++;
        }

        return false;
    }
}