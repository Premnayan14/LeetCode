class Solution {
    public int maximumValue(String[] strs) {
        int mx = Integer.MIN_VALUE;
        for (int i = 0; i < strs.length; i++) {
            int x = strs[i].length();
            for (int j = 0; j < strs[i].length(); j++) {
                if (strs[i].charAt(j) > '9') {
                    if (x > mx) {
                        mx = x;
                    }
                    break;
                }
                if (j == strs[i].length() - 1) {
                    int e = Integer.parseInt(strs[i]);
                    if (e > mx) {
                        mx = e;
                    }
                }
            }
        }
        return mx;
    }
}