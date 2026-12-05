class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int n = 0;
        if(word1.length() != word2.length()){
        n = Math.min(word1.length(),word2.length());
        }else{
            n = word1.length();
        }

        for(int i = 0;i<=n - 1;i++){
            sb.append(word1.charAt(i));
            sb.append(word2.charAt(i));
        }
        if(word1.length() > word2.length()){
            for(int i = n;i<word1.length();i++){
                sb.append(word1.charAt(i));
            }
        }
        if(word1.length() < word2.length()){
            for(int i = n;i<word2.length();i++){
                sb.append(word2.charAt(i));
            }
        }
        return sb.toString();
        
    }
}