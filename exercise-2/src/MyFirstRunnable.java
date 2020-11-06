public class MyFirstRunnable implements Runnable{

    private String str;

    public void setStr(String str){
        this.str = str;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + "is running, string: "  + this.str);
        if(Analyze.match1(this.str)){
            System.out.println(this.str + ": yes");
        } else {
            System.out.println(this.str + ": no");
        }
    }
}
