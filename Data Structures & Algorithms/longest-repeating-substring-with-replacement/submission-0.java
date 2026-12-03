class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int left = 0, right = 0;
        int result = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        for (; right < n; right++) {
            char currChar = s.charAt(right);
            map.put(currChar, map.getOrDefault(currChar, 0) + 1);

            int windowLen = right - left + 1;
            int mostRepeat = 0;

            for (int repeat : map.values()) {
                mostRepeat = Math.max(mostRepeat, repeat);
            }

            while (windowLen - mostRepeat > k) {
                char leftChar = s.charAt(left);

                map.put(leftChar, map.get(leftChar) - 1);

                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }

                left++;
                windowLen = right - left + 1;

                mostRepeat = 0;

                for (int repeat : map.values()) {
                    mostRepeat = Math.max(mostRepeat, repeat);
                }
            }

            result = Math.max(result, windowLen);
        }

        return result;
    }
}