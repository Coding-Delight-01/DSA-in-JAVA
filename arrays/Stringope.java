// You are given a string s consisting of digits. Perform the following operation repeatedly until the string has exactly two digits:

// For each pair of consecutive digits in s, starting from the first digit, calculate a new digit as the sum of the two digits modulo 10.
// Replace s with the sequence of newly calculated digits, maintaining the order in which they are computed.
// Return true if the final two digits in s are the same; otherwise, return false
import java.util.*;
public class Stringope {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        StringBuilder sb=new StringBuilder();
        sb.append(s);

        for(int i=1;i<sb.length() && sb.length()>2;i++){

            int temp = ((sb.charAt(i)-'0') + (sb.charAt(i-1)-'0'))%10;
            sb.setCharAt(i-1, (char)(temp+'0'));

            if(i==sb.length()-1){
                sb.deleteCharAt(i);
                i=0;
            } 
        }

        if(sb.charAt(0)==sb.charAt(1))
            System.out.println(true);
        else
            System.out.println(false);

        sc.close();
    }
}