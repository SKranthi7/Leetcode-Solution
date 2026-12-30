class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(String ch:arr){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int c=0;
        for(String s:arr){
            
            if(map.get(s)==1){
                c++;
                System.out.print(s);
            }
            if(c==k){
                return s;
            }
        }
        return "";
    }
}