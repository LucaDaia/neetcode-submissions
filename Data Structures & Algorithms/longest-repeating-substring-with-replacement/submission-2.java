class Solution {
    public int characterReplacement(String s, int k) {
        
        int[] freq = new int[26];
        int currMax = 0;
        int res = 0;

        int l = 0;
        for(int r = 0;r< s.length(); r++) {

            freq[s.charAt(r) - 'A']++;
            currMax = Math.max(freq[s.charAt(r) - 'A'], currMax);

            while((r-l+1) - currMax > k) {
                freq[s.charAt(l) - 'A']--;
                l++;
            }

            res = Math.max(res, (r-l+1));

        }

        return res;
    }
}
