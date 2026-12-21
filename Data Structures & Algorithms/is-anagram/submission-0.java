class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sSort = s.toCharArray();
        Arrays.sort(sSort);
        String sSorted = new String (sSort);

        char[] tSort = t.toCharArray();
        Arrays.sort(tSort);
        String tSorted = new String (tSort);

        return tSorted.equals(sSorted);
    }
}
