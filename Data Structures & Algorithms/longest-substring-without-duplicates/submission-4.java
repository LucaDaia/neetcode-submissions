class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> window = new HashSet<>();

        int l = 0;
        char[] input = s.toCharArray();
        int longest = 1;

        if (s.length() == 0) return 0;
        window.add(input[0]);
        
        for(int r = 1; r<input.length; r++) {

            if(window.contains(input[r])) {
                while(window.contains(input[r])) {
                    window.remove(input[l]);
                    l++;
                }
            }
            longest = Math.max(longest, r - l + 1);
            window.add(input[r]);
        }

        return longest;
    }
}
