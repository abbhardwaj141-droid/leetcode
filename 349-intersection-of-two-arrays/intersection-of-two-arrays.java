class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> st = new HashSet<>();
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<nums1.length; i++){
            st.add(nums1[i]);
        }
        for(int i=0; i<nums2.length; i++){
            if(st.contains(nums2[i])){
                set.add(nums2[i]);
            }
        }
        int[] ans = new int[set.size()];
        int i = 0;
        for(int x : set) {
            ans[i] = x;
            i++;
        }
        return ans;
    }
}