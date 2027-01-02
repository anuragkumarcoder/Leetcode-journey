class Solution {
    public int secondHighest(String s) {
        int[] arr=new int[10];
        for(char x: s.toCharArray()){
            if(Character.isDigit(x)){
                arr[x-'0']++;
            }
        }
        boolean flag=false;
        for(int i=9;i>=0;i--){
            if(!flag && arr[i]>0){
                flag=true;
                continue;
            }
            if(arr[i]>0){
                return i;
            }
            
        }
        return -1;


    }
}