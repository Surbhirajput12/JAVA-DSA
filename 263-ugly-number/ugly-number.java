class Solution {
    public boolean isUgly(int n) {
        if(n == 1) return true ;
        if(n<=0) return false;
        else if(n % 2 == 0) {
           return isUgly(n/2);
        }
        else if(n % 3 == 0) {
            return isUgly(n/3);
        }
        else if(n % 5 == 0) {
           return isUgly(n/5);
        }
        return false ;
    }
}

        // if(n<=0) return false;
        // // Repeatedly divide by 2 while divisible
        // while (n % 2 == 0) {
        //     n /= 2;
        // }
        
        // // Repeatedly divide by 3 while divisible
        // while (n % 3 == 0) {
        //     n /= 3;
        // }
        
        // // Repeatedly divide by 5 while divisible
        // while (n % 5 == 0) {
        //     n /= 5;
        // }
        // return n == 1;