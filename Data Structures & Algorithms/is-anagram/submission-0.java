class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        HashMap<Character, Integer> firstAnagramMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (firstAnagramMap.containsKey(c)) {
                firstAnagramMap.put(c, firstAnagramMap.get(c) + 1);
            } else {
                firstAnagramMap.put(c, 1);
            }
        }

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (!firstAnagramMap.containsKey(c)) {
                return false;
            }
            firstAnagramMap.put(c, firstAnagramMap.get(c) - 1);
            if (firstAnagramMap.get(c) < 0) {
                return false;
            }
        }

        return true;
    }
}
