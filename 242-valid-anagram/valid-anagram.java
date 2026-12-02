class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
       HashMap<Character,Integer> map=new HashMap<>();
       HashMap<Character,Integer> map2=new HashMap<>();
       for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
       }
       for(int j=0;j<t.length();j++){
            char bh=t.charAt(j);
            map2.put(bh,map2.getOrDefault(bh,0)+1);
       }
       
    return map.equals(map2);
    }
}