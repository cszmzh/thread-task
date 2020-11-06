import java.io.*;

public class Problem1_2 {
    public static void main(String[] args) throws IOException {
        // read file
        File file = new File("str.txt");
        // Construct a BufferedReader class to read files
        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));
        String s = null;
        while((s = br.readLine())!=null){//readLine
            String finalS = s;
            new Thread(){
                public void run(){
                    int b=0;
                    for(int i = 0; i< finalS.length(); i++){
                        if(finalS.substring(i,i+1).equals("b")){
                            b++;
                        }
                    }
                    // odd 'b'
                    if(b%2!=0){
                        System.out.printf(finalS + "： yes\n");
                    } else if(b%2==0){
                        System.out.printf(finalS + "： no\n");
                    }
                }
            }.start();
        }
    }
}
