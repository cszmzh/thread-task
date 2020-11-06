import java.util.HashMap;

public class Analyze {
    public static boolean match1(String str){
        // Count the characters and store them in the hashmap.
        char[] chars = str.toCharArray();
        HashMap<Character, Integer> map = new HashMap();
        for(char s : chars){
            if(!map.containsKey(s)){
                map.put(s, 1);
            } else {
                map.put(s, map.get(s)+1);
            }
        }

        // Determine whether it meets the requirements: an odd number of b.
        if(map.containsKey('b') && map.get('b') % 2 != 0){
            return true;
        } else {
            return false;
        }
    }

    public static boolean match2(String str){
        // Determine whether it meets the requirements: contains aab substring.
        if(BM.pattern(str, "aab") != -1){
            return true;
        } else {
            return false;
        }
    }
}
