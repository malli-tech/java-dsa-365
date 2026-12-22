class Solution {
    public int minDeletion(String s, int k) {
        int[] f= new int[26];
        for(int i=0;i<s.length();i++){
           f[s.charAt(i)-'a']++;
        }
        ArrayList<Integer>a=new ArrayList<>();
        for(int i=0;i<26;i++){
            if(f[i]>0){
                a.add(f[i]);
            }
        }
        Collections.sort(a);
        int d=0;
        int remove = Math.max(0, a.size() - k);
        for (int i = 0; i < remove; i++) {
           d += a.get(i);
}
        return d;
    }
}