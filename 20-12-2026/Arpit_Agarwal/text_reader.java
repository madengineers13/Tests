import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class text_reader {

    public String readText(){
        StringBuilder content = new StringBuilder();
        try{
            FileReader file = new FileReader("lipsum.txt");
            BufferedReader reader = new BufferedReader(file);

            String line;
            while((line = reader.readLine()) != null){
                content.append(line).append("\n");
            }
            if(content.isEmpty()){
                System.out.println("The file is empty");
                return "";
            }
            return content.toString();

        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (IOException e) {
            System.out.println("Unexpected error");
        }
        return null;
    }
}
