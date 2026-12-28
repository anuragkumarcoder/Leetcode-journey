class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] diff=new int[n+1];
        for(int i=0;i<n;i++){
           int v= lights[i];
           if(v>0){
            int l=Math.max(0, i - v);
           int r=Math.min(n - 1, i + v);
           diff[l]++;
           diff[r+1]--;
           }
           
        }
        int sum=0;
        boolean[] lit=new boolean[n];
        for(int i=0;i<n;i++){
            sum+=diff[i];
            if(sum>0){
                lit[i]=true;
            }else{
                lit[i]=false;
            }
        }
        int ans=0;
        for(int i=0;i<n;i++){
            if(lit[i]==false){
                ans++;
                i+=2;
            }
        }
        return ans;
    }
}