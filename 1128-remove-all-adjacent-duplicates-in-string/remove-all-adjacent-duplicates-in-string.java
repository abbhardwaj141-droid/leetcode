class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        String str = "";
        String arr = "";
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
           if(st.size() > 0 && st.peek() == ch)st.pop();
           else st.push(ch);
        }
        while(st.size() != 0){
            str = str + st.pop();
        }
        for(int i=str.length()-1; i>=0; i--){
            arr = arr + str.charAt(i);
        }
        return arr;
    }
}