import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamDemo{
    public static void main(String[] args) throws IOException {

        FileInputStream fin = new FileInputStream("D://file.txt");
        FileOutputStream fout = new FileOutputStream("D://file.txt");

        int i ;
        while((i = fin.read()) != -1)
        {
            fout.write(i);
        }
        fin.close();
        fout.close();

        System.out.println("file copied succesffully using Byte steam");
        
    }
}