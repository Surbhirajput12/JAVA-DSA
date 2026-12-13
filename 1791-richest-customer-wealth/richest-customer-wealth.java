class Solution {
    public int maximumWealth(int[][] acc) {
        int cos = acc.length ;
        int bank = acc[0].length ;
        int wealth = 0;
        for(int i = 0; i< cos ; i++){
            int sum = 0;
            for(int j = 0; j< bank ; j++){
                sum = sum + acc[i][j];
            }
            wealth = Math.max(wealth , sum);
        }
        return wealth ;
    }
}