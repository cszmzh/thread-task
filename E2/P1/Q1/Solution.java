import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        int len = input.length();
        int count = 0;
        for (int i = 0; i < len; i++) {
            if (input.charAt(i) == 'b') count++;
        }
        if (count % 2 == 0) {
            System.out.println("no");
        } else {
            System.out.println("yes");
        }
    }
}
