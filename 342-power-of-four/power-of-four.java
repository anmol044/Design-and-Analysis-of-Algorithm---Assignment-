class Solution {
    public boolean isPowerOfFour(int n) {
        return power(n);
    }
    public static boolean power(int n){
        if(n == 1){
            return true;
        }
        if(n <= 0){
            return false;
        }
        while(n > 1){
            if(n % 4 != 0){
                return false;
            }else{
                n = n/4;
            }
        }
        return power(n);
    }
}