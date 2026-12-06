import java.util.*;
class LC13{

    public static int romanToInt(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        int n = s.length();
        if(n==0) return 0;
        int num=map.get(s.charAt(n-1));
        int prev=num;

        for(int i=n-2;i>=0;i--){
            int curr = map.get(s.charAt(i));
            if(curr<prev) num-=curr;
            else num+=curr; 
            prev=curr;
        }
        return num;
        
    }
    public static void main(String[] args){
        String s="LVII";
        romanToInt(s);
    }
}