class Solution {
    public boolean isVowel(char v){
        if(v == 'a' || v == 'e' || v == 'i' || v == 'o' || v == 'u' || v == 'A' || v == 'E' || v == 'I' || v == 'O' || v == 'U'){
            return true ;
        }
        return false;
    }
    public String reverseVowels(String s) {
        char[] ch = s.toCharArray();
        int low = 0;
        int high =ch.length -1;
        while(low<high){
            if(isVowel(ch[low]) && isVowel(ch[high])){
                char temp = ch[low];
                ch[low] = ch[high];
                ch[high] = temp;
                low++;
                high--;
            }
            else if(isVowel(ch[low]) == true && isVowel(ch[high]) == false){
                high--;
            }
            else if(isVowel(ch[low]) == false && isVowel(ch[high]) == true){
                low++;
            }
            else {
                low++;
                high--;
            }
        }
        return new String(ch);
        }
    }
