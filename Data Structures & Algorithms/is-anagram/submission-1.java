class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> sMap = new HashMap<>();
        Map<Character, Integer> tMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++){
            char curr = s.charAt(i);
            sMap.put(curr, sMap.getOrDefault(curr,0)+1);
        }
        for (int i = 0; i < t.length(); i++){
            char curr = t.charAt(i);
            tMap.put(curr, tMap.getOrDefault(curr,0)+1);
        }
        return sMap.equals(tMap);
    }
}
