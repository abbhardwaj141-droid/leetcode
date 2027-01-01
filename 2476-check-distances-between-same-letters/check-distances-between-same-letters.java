class Solution {
    public boolean checkDistances(String s, int[] distance) {
        HashSet<Character> set = new HashSet<>();
        int[] arr = new int[26];
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(set.contains(ch)) {
                int diff = i - arr[ch - 'a'] - 1;
                if(diff != distance[ch - 'a']) {
                    return false;
                }
            }
            else {
                set.add(ch);
                arr[ch - 'a'] = i;
            }
        }
        return true;
    }
}