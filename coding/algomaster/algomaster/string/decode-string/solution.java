class Solution {
    public String decodeString(String s) {
     Stack<Character> st = new Stack<>();
     StringBuilder result = new StringBuilder();
     for(int i=0;i<s.length();i++){
        if(s.charAt(i)==']'){
                StringBuilder sb = new StringBuilder();
                while(st.peek()!='['){
                    sb.insert(0,st.pop());
                }
                st.pop();
                StringBuilder number = new StringBuilder();
                while(!st.isEmpty() && st.peek()>='0' && Character.isDigit(st.peek())){
                    number.insert(0,st.pop());
                }
                int num = Integer.parseInt(number.toString());
                StringBuilder repeat = new StringBuilder();
                for(int j=0;j<num;j++){
                    repeat.append(sb);
                }
                for(char ch:repeat.toString().toCharArray()){
                    st.push(ch);
                }
            }
            else{
                st.push(s.charAt(i));
        }
     }
     while(!st.isEmpty()){
        result.append(st.pop());
      }
     return result.reverse().toString();   
   }
}