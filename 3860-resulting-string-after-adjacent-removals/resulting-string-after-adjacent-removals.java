class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!st.isEmpty()){
                char top = st.peek();
                int diff = Math.abs(ch - top);
                if(diff == 1 || diff == 25){
                    st.pop();
                    continue;
                }
            }
            st.push(ch);
        }
        StringBuilder ans = new StringBuilder();
        while(st.size() != 0){
            ans = ans.append(st.pop());
        }
        ans.reverse();
        return ans.toString();
    }
}