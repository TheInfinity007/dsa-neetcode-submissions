class Solution {

    public boolean isNum(char ch) {
        return ch >= '0' && ch <= '9';
    }

    public String encode(List<String> strs) {
        String res = "";
        for (String s : strs) {
            res += s.length() + "#" + s;
        }
        return res;
    }

    public List<String> decode(String str) {

        List<String> res = new ArrayList<>();

        int i = 0;
        while (i < str.length()) {
            String numString = "";

            while (i < str.length()) {
                char ch = str.charAt(i);
                
                if(isNum(ch)){
                    numString += ch;
                }

                if(ch == '#'){
                    i++;
                    break;
                }
                // System.out.println("i: " + i + " numString: " + numString);
                i++;
            }

            String result = "";
            int strLength = Integer.parseInt(numString);
            while(strLength > 0){
                result += str.charAt(i);
                i++;
                strLength--;
            }

            // System.out.println("i: " + i +  " result = " + result);
            res.add(result);
        }

        return res;
    }
}
