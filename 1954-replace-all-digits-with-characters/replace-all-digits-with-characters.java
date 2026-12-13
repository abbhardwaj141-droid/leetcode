class Solution {
    public String replaceDigits(String s) {
        char str[] = s.toCharArray();
        for (int i = 1; i < str.length; i += 2) {
            int c = str[i] - '0';
            str[i] = (char)(str[i - 1] + c);
        }
        return new String(str);
    }
}