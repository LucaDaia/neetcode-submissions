
class Solution {
    public String minWindow(String s, String t) {

        if (t.length() > s.length()) return "";

        int[] freqT = new int[128];
        int[] freqWindow = new int[128];

        int[] res = new int[2];
        res[0] = 0;
        res[1] = -1;

        for (int i = 0; i < t.length(); i++) {
            freqT[t.charAt(i)]++;
        }

        int needed = 0;
        int have = 0;

        for (int i = 0; i < 128; i++) {
            if (freqT[i] != 0) {
                needed++;
            }
        }

        int l = 0;

        for (int r = 0; r < s.length(); r++) {

            int curr = s.charAt(r);
            freqWindow[curr]++;

            if (freqT[curr] > 0 &&
                freqWindow[curr] == freqT[curr]) {
                have++;
            }

            while (have == needed) {

                if (res[1] == -1 || r - l < res[1] - res[0]) {
                    res[0] = l;
                    res[1] = r;
                }

                int left = s.charAt(l);

                if (freqT[left] > 0) {
                    if (freqWindow[left] == freqT[left]) {
                        have--;
                    }
                    freqWindow[left]--;
                }

                l++;
            }
        }

        if (res[1] == -1) return "";

        return s.substring(res[0], res[1] + 1);
    }
}
