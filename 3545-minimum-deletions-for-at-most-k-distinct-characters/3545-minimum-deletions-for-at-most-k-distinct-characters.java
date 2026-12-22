class Solution {
    public int minDeletion(String s, int k) {
        char[] x=s.toCharArray();
        Arrays.sort(x);
        List<Integer> list=new ArrayList<>();
        char z=x[0];
        int i=0;
        for(char y : x){
            if(y==z){
                i++;
            }else{
                list.add(i);
                i=1;
                z=y;
            }
        }
        list.add(i);
        Collections.sort(list);
        int a=0;
        
        while(list.size()>k){
            a+=list.remove(0);
        }
        return a;
    }
}