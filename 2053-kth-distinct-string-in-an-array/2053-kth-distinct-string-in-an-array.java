class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(String x:arr){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        for(String x : arr){
            int y=map.get(x);
            if(y==1){
                k--;
                if(k==0){
                    return x;
                }
            }    
           
        }
        return "";
    }
}