import java.io.*;

public class ProblemTwoQ1 {
    public static void main(String[] args) throws IOException {

        // Read different strings from the file.
        File file = new File("test.txt");
        FileReader fileReader = new FileReader(file);
        BufferedReader reader = new BufferedReader(fileReader);

        String line = "";
        while((line = reader.readLine()) != null){
            // Allocate threads
            MyFirstRunnable tem = new MyFirstRunnable();
            tem.setStr(line);
            new Thread(tem).start();
        }
    }
}
