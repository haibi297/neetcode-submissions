class Solution {
    public boolean isAnagram(String s, String t) {
        ArrayList<Character> set = new ArrayList<>();
        ArrayList<Character> set2 = new ArrayList<>();

        for(int i =0; i<s.length();i++){
            set.add(s.charAt(i));
        }
        for (int i=0; i<t.length();i++){
            set2.add(t.charAt(i));
        }
        Collections.sort(set);
        Collections.sort(set2);
        return (set.equals(set2));
    }
}
