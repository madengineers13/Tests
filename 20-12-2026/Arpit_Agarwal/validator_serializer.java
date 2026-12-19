import java.io.*;

public class validator_serializer {

    public void validateText(String text) throws InvalidCharacterException{
        for (int i = 0; i < text.length(); i++){
            char c = text.charAt(i);
            if(!(c >= 'A' && c <= 'Z') && !(c >= 'a' && c <= 'z') && c != ' ' && c != '.' && c != '_' && c != ','){
                throw new InvalidCharacterException("Invalid character: " + c);
            }
        }
    }

    public String rotateText(String text, int k){
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++){
            char c = text.charAt(i);
            if(c >= 'A' && c <= 'Z'){
                c = (char)('A' + (c - 'A' + k) % 26);
            } else if(c >= 'a' && c <= 'z'){
                c = (char)('a' + (c - 'a' + k) % 26);
            }
            result.append(c);
        }
        return result.toString();
    }

    public String serialize(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++){

            char c = text.charAt(i);
            int temp = 0;
            if(c >= 'A' && c <= 'Z'){
                temp = c - 'A' + 1;
            } else if(c >= 'a' && c <= 'z'){
                temp = c - 'a' + 1;
            }else if(c == ' '){
                temp = 0;
            }else if(c == '.'){
                temp = 27;
            } else if (c == ',') {
                temp = 28;
            } else if (c == '_') {
                temp = 30;
            }
            result.append(String.format("%02d",temp)).append(" ");
        }
        return result.toString();
    }
    public void saveOutput(String text){
        try(FileWriter writer = new FileWriter("encrypted.txt")) {
            writer.write(text);
        } catch (IOException e) {
            System.out.println("Error saving output");
        }
    }
}
