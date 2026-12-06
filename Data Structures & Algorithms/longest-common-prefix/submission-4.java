class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder();
        if(strs.length == 0){
            sb.append("");
        }
        int size = 300;
        for(String st : strs){
            size = Math.min(size,st.length());

        }
        for(int i = 0;i<size;i++){
            char ch = strs[0].charAt(i);
            for(int j = 1;j<strs.length;j++){
                if(strs[j].charAt(i) != ch){
                    return sb.toString();
                }
            }
            sb.append(ch);
        }
        return sb.toString();
       
        
    }
}