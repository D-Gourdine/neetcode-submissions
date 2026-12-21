class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, Integer> freq = new HashMap<>();
        List<List<String>> ans = new ArrayList<>();

        for (int i = 0; i < strs.length;i++){
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);

            if (freq.containsKey(sorted)) {
                int index = freq.get(sorted);
                ans.get(index).add(strs[i]);
            }
            else {
                int lengthAns = ans.size();
                freq.put(sorted,lengthAns);
                List<String> group = new ArrayList<>();
                group.add(strs[i]);
                ans.add(group);
                // ans.add(new ArrayList<>(Arrays.asList(strs[i])));

            }
        }




        return ans;
    }
}
