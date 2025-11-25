import java.io.*;
public class Bytestream{
    public static void main(String[] args) throws IOException {
        FileInputStream in = new FileInputStream("input.txt");
        FileOutputStream out = new FileOutputStream("bytecopy.txt");
        int c;
        while ((c = in.read()) != -1) 
        out.write(c);
        in.close();
        out.close();
        System.out.println("File copied using byte stream.");
    }
}
