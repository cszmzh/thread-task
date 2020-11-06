import java.util.Scanner;

public class Problem1_1 {
    public static void main(String[] args) {
        // input
        Scanner input = new Scanner(System.in);
        String str = input.nextLine();
        int b = 0;
        for(int i=0;i<str.length();i++){
            if(str.substring(i,i+1).equals("b")){
                b++;
            }
        }
        // odd 'b'
        if(b%2!=0){
            System.out.printf("yes\n");
        } else if(b%2==0){
            System.out.printf("no\n");
        }
    }
}
