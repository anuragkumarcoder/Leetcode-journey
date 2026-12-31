class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length+2;
        int[] arr=new int[n];
        for(int[] x : edges){
            arr[x[1]]++;
            arr[x[0]]++;
            
        }
        int max=-1;
        int ind=-1;
       for(int i=0;i<n;i++){
        int temp=max;
        max=Math.max(max,arr[i]);
        if(temp!=max){
            ind=i;
        }
       }

        return ind;
    }
}