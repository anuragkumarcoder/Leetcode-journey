class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> list=new ArrayList<>();
        HashMap<String,List<String>> map=new HashMap<>();
        for(String s : strs){
            char[] ch=s.toCharArray();
            Arrays.sort(ch);
            String str=new String(ch);
              if (!map.containsKey(str)){
                map.put(str,new ArrayList<>());
            }
            List<String> temp=map.get(str);
                 temp.add(s);
                 map.put(str,temp);
            
            

        }
        for(String x : map.keySet()){
            list.add(map.get(x));
        }
        return list;
    }
}