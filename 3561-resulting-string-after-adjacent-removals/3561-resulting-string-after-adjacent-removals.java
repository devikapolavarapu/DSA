class Solution {
    public String resultingString(String s) {

        char[] chars = new char[s.length()];
        int idx = 0;

        for (char ch : s.toCharArray()) {

            if (idx > 0) {
                
                char prev = chars[idx - 1];

                if (Math.abs(ch - prev) == 1 || Math.abs(ch - prev) == 25) {
                    idx--;
                    continue;
                }
            }

            chars[idx++] = ch;
        }

        return new String(chars, 0, idx);
    }
}