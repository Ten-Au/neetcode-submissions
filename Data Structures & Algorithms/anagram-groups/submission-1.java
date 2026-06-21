class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramList = new HashMap<>();

        for (String s : strs) {
            int[] count = new int[26]; //alpahbet count 
            for (char c : s.toCharArray()) {
                count[c - 'a']++; // ex: "ant" -> a 1 b 0 c 0 d 0 ... n 1 etc.
            }
            String key = Arrays.toString(count); //put it as a key anagram pattern
            anagramList.putIfAbsent(key, new ArrayList<>()); // if no patterns exist, put this one as the first encountered
            anagramList.get(key).add(s); //if another word matches the pattern, add it to the appropriate key
        }

        return new ArrayList<>(anagramList.values());
    }
}
