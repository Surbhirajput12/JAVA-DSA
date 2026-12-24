class Solution {

    public int answer(int a,int b,int sum , int n){
        if(n == 1) return a;
        if(n ==2) return b;
        sum = a+b;
        a = b;
        b = sum ;
        return answer(a,b,sum,n-1);
    }

    public int climbStairs(int n) {
       int a = 1;
       int b = 2;
       int sum = 0;
       return answer(a,b,sum,n);
    }
}
















        // int a = 1;
        // int b = 2;
        // int sum = 0;
        // if(n == 1) return n;
        // if(n == 2) return n;
        // for(int i = 3; i<= n ; i++){
        //     sum = a + b;
        //     a = b;
        //     b = sum;
        // }
        // return sum;