import java.util.HashMap;

public class SelfRunnable2 implements Runnable{
    private String str;

    public void setStr(String str){
        this.str = str;
    }

    public void run() {
        if(FindStr.match(str, "aab")){
            System.out.println("yes");
        }else {
            System.out.println("no");
        }
    }
}
