class Solution {
    public int nextBeautifulNumber(int n) {
        for (int i = n + 1; i <= 1224444; i++) {
            if (isBalanced(i)) {
                return i;
            }
        }
        return 0;
    }

    boolean isBalanced(int n) {
        int[] freq = new int[10];
        for (char ch : ("" + n).toCharArray()) {
            freq[ch - '0']++;
        }


        for (int i = 0; i < 10; i++) {
            if (freq[i] == 0) {
                continue;
            }

            if (freq[i] != i) {
                return false;
            }
        }
        return true;
    }
}
