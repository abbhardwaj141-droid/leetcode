class Solution {
    public String largestGoodInteger(String num) {
        int max = -1;
        for(int i = 0; i < num.length()-2; i++) {
            if(num.charAt(i) == num.charAt(i+1) && num.charAt(i) == num.charAt(i+2)) {
                max = Math.max(max, (int)num.charAt(i));
            }
        }
        if(max == -1) return "";
        String s = "";
        for(int i = 0; i < 3; i++) {
            s = s + (char)max;
        }
        return s;
    }
}