import java.util.HashMap;
import java.util.Scanner;
public class p1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        char[] c = input.toCharArray();
        HashMap<Character, Integer> map = new HashMap();
        for(char s : c){
            if(map.containsKey(s)){
                map.put(s, map.get(s)+1);
            } else {
                map.put(s, 1);
            }
        }

        // odd b
        if(map.get('b') % 2 != 0){
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }
}
