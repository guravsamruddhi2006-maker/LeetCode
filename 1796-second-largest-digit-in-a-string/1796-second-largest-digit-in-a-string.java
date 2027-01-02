class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int slarget = -1;
        int larget = -1;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                int digit = ch - '0';

                if (digit > larget) {
                    slarget = larget;
                    larget = digit;
                }
                else if (digit < larget && digit > slarget) {
                    slarget = digit;
                }
            }
        }

        return slarget;
    }
}