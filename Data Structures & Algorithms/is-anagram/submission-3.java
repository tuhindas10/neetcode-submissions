class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();
        int m = t.length();

        if(n != m) return false;
        
        HashMap<Character, Integer> mpp = new HashMap<>();

        for(int i=0; i<n; i++) {
            if(mpp.containsKey(s.charAt(i))) {
                mpp.put(s.charAt(i), mpp.get(s.charAt(i))+1);
            }else{
                mpp.put(s.charAt(i), 1);
            }
        }

        for(int i=0; i<m; i++) {
            if(mpp.containsKey(t.charAt(i))) {
                mpp.put(t.charAt(i), mpp.get(t.charAt(i))-1);
            }else{
                continue;
            }
        }

        for(Map.Entry<Character, Integer> e : mpp.entrySet()) {
            if(e.getValue() != 0) return false;
        }
        return true;
    }
}
