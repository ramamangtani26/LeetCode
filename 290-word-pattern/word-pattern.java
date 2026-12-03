class Solution {
    public boolean wordPattern(String pattern, String s) {
        
        String[] words=s.split("\\s+");
        if(pattern.length()!=words.length){
            return false;
        }
        HashMap<Character,String> map1=new HashMap<>();
        HashMap<String,Character> map2=new HashMap<>();
        for(int i=0;i<pattern.length();i++){
            char ch=pattern.charAt(i);
            String k=words[i];
            if(map1.containsKey(ch)){
                if(!map1.get(ch).equals(k)){
                    return false;
                }
            }
            if(map2.containsKey(k)){
                if(!map2.get(k).equals(ch)){
                    return false;
                }
            }
            map1.put(ch,k);
            map2.put(k,ch);
        }
        return true;
    }
}