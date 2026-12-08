public class leetcode392 {
    public static boolean isSubsequence(String s, String t) {
        int n = s.length();
        int n1 = t.length();

        int i = 0, j = 0;

        while (i < n && j < n1) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }

            j++;
        }

        return i == n;
    }

    public static void main(String[] args) {
        String s="abc";
        String t="ablmcfgh";
        System.out.println(isSubsequence(s,t));

        
    }
    
}
