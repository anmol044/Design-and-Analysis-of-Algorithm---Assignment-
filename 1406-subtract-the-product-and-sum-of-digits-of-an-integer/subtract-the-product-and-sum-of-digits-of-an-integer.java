class Solution {
    public int subtractProductAndSum(int n) {
        if(n == 0){
            return 0;
        }
        int a = sum(n, 0);
        int b = product(n, 1);

        return b-a;
    }
    public int sum(int n, int sum){
        while(n > 0){
            int digits = n % 10;
            sum += digits;
            n /= 10;
        }
        return sum;
    }

    public int product(int n, int pro){
        while(n > 0){
            int digits = n % 10;
            pro *= digits;
            n /= 10;
        }
        return pro;
    }
}