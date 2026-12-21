class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> s1 = new Stack<>();
        int n = s.length();
        for(int i =0; i<n; i++){
            if(s1.isEmpty() == false && ((s.charAt(i) == s1.peek()))){
                s1.pop();
            }
            else{
                s1.push(s.charAt(i));
            }
        }
        String res = "";
        while(s1.size() >0){
            res = s1.pop() + res;
        }
        return res ;
    }
}