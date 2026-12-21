class Solution {
    public int minLengthAfterRemovals(String s) {
        Stack<Character> s1 = new Stack<>();
        for(int i = 0; i<s.length() ; i++){
            if(s1.isEmpty() == false && s1.peek() != s.charAt(i)){
                s1.pop();
            }
            else{
                s1.push(s.charAt(i));
            }
        }
        return s1.size();
    }
}

// int ca = 0;
//         int cb = 0;
//         int n = s.length();
//         for(int i = 0; i<n; i++){
//             if(s.charAt(i) == 'a') ca++;
//             else cb++;
//         }
//         return Math.abs(ca-cb);
// By my approach (same)

// import java.util.*;
// public class Main {
//     public static void main(String[] args) {
//       String s = "aaabb";
//       int ac = 0;
//       int ab = 0;
//       for(int i = s.length()-1; i>=0; i--){
//         if(s.charAt(i) == 'a') ac++;
//         else ab++;
//       }
//       System.out.println(Math.abs(ac - ab));
//     }
// }