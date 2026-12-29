class Solution {
    public int numberOfSteps(int num) {
        if(num == 0){
            return 0;
        }
        int ans = zero(num, 0);
        return ans;

    }
    public int zero(int num, int count){
        while(num != 0){
            if(num % 2 == 0){
                num /= 2;
                count++;
            }else{
                num = num - 1;
                count++;
            }
        }
        return count;
    }
}