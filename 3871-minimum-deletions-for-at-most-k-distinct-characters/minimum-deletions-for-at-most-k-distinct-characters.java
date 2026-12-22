class Solution {
    public int minDeletion(String s, int k) {
        int count = 0;
        int[] freq = new int[26];
        for(int i = 0; i < s.length(); i++){
            freq[s.charAt(i) - 'a']++;
        }
        for(int i = 0; i < 26; i++){
            if(freq[i] > 0){
                count++;
            }
        }
        if(count <= k){
            return 0;
        }
        Arrays.sort(freq);
        int ans = 0;
        int remove = count - k;
        for(int i = 0; i < 26; i++){
            if(freq[i] > 0 && remove > 0){
                ans += freq[i];
                remove--;
            }
        }
        return ans;
    }
}