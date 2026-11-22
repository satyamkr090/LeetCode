public class L2124 {
    public static boolean checkString(String s) {
        int n = s.length();
        for (int i = 1; i < n; i++) {
            if (s.charAt(i - 1) == 'b' && s.charAt(i) == 'a')
                return false;
        }
        return true;
    }
    public static void main(String[] args) {
        String s = "aaaabbaab";
        System.out.println(checkString(s));
    }
}
