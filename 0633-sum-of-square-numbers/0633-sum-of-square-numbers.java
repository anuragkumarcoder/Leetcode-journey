class Solution {
    public boolean judgeSquareSum(int c) {
        long x=(long)Math.sqrt(c);
        long y=0;
        while(x>=y){
            long z=(x*x)+(y*y);
            if(z==c) return true;
            else if(z>c){
                x--;
            }else{
                y++;
            }
        }
        return false;
    }
}