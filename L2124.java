public class L2124 {
    public static boolean checkString(String s) {
        int i = 1;
        while (i < s.length()) {
            if(s.charAt(i) == 'a' && s.charAt(i-1) == 'b'){
                return false;
            }
            i++;
        }
        return true;
        
                //Approach1:
        // int n = s.length();
        // for (int i = 1; i < n; i++) {
        //     if (s.charAt(i - 1) == 'b' && s.charAt(i) == 'a')
        //         return false;
        // }
        // return true;

                //Approach 2:
        //return !s.contains("ba");

                //Approach 3:
        // for (int i = 1; i < s.length(); i++) {
        //     if (s.charAt(i - 1) > s.charAt(i))
        //         return false;
        // }
        // return true;
    }
    public static void main(String[] args) {
        String s = "aaabbb";
        System.out.println(checkString(s));
    }
}
