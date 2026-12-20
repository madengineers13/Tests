import java.io.*;

public class library {
    public void encrypt(){
        matrix_ops matrix = new matrix_ops();
        text_reader read = new text_reader();
        validator_serializer vs = new validator_serializer();

        matrix.generateMatrix();
        int k = Math.floorMod(matrix.getk(), 26);

        try(FileWriter writer = new FileWriter(".key")) {
            writer.write(String.valueOf(k));
        } catch (IOException e) {
            System.out.println("Error saving .key");
        }

        try {
            String text = read.readText();
            if(text == null) return;
            vs.validateText(text);
            String rotate = vs.rotateText(text, k);
            String encrypted = vs.serialize(rotate);
            vs.saveOutput(encrypted);
        }catch (InvalidCharacterException e){
            System.out.println(e.getMessage());
        }
    }
}
