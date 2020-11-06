import java.util.Scanner;

public class ProblemOne {

    public static void main(String[] args) {
        String str = "";

        // Enter the string.
        Scanner scan = new Scanner(System.in);
        str = scan.next();

        if(Analyze.match1(str)){
            System.out.println("yes");
        } else{
            System.out.println("no");
        }
    }
}
