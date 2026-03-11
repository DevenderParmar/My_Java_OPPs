import java.io.File;
import java.io.IOException;


public class FileDemo {
    public static void main(String[] args) {
        try{
            File file = new File("C://login.txt");
            if(file.createNewFile())
            {
                System.out.println("new file is created");
            }
            else{
                if(file.exists())
                {
                    System.out.println("FIle already exists.");
                }
            }

        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }
}
