class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> a = new ArrayList<>();
        if(digits.length()==0)
        return a;
        String[] map = {
            "","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"
        };
        backtrack(digits,0,"",a,map);
        return a;
    }
    void backtrack(String digits,int index,String c,List<String> a,String[] map){
        if(index == digits.length()){
            a.add(c);
            return;
        }
        String l = map[digits.charAt(index)-'0'];
        for(char ch : l.toCharArray()){
            c+=ch;
            backtrack(digits, index+1,c,a,map);
            c = c.substring(0,c.length()-1);
        }
    }
}