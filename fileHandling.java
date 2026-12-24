import java.io.*;
public class fileHandling {
    public static void main(String args[]) throws IOException{
        File file = new File("abc.txt");
        file.createNewFile();
        FileWriter fw = new FileWriter(file);
        fw.write("...Hello World...\n");
        fw.close();
        FileWriter aw = new FileWriter(file, true);
        aw.write("File Handling");
        aw.close();
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        while((line = br.readLine()) != null){
            System.out.println(line);
        }
        br.close();
    }
}
