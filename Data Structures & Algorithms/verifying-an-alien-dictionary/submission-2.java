class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        HashMap<Character,Integer> ord = new HashMap<>();
        int cnt = 0;
        for(char ch : order.toCharArray()){
            ord.put(ch,cnt++);
        }
        for(int i=1;i<words.length;i++){
            String s1 = words[i-1], s2 = words[i];
            int j=0;
            for(;j<Math.min(s2.length(),s1.length());j++){
                if(ord.get(s1.charAt(j))<ord.get(s2.charAt(j))){
                    j=Integer.MAX_VALUE;
                    break;
                }
                else if(ord.get(s1.charAt(j))>ord.get(s2.charAt(j))){
                    System.out.println(s1.charAt(j) + " , " +s2.charAt(j));
                    return false;
                }
            }
            if(j<s1.length()) return false;
        }
        return true;
    }
}