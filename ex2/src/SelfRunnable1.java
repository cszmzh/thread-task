import java.util.HashMap;

public class SelfRunnable1 implements Runnable{
    private String str;

    public void setStr(String str){
        this.str = str;
    }

    @Override
    public void run() {
        char[] c = str.toCharArray();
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
