import java.io.FileWriter;
import java.io.IOException;

public class TextSaver
{
    public boolean saveText(String filePath, String content){
    if (filePath == null || content == null) {
            return false;
        }

        // TODO 2: try-catch (IOException) ашиглаж PrintWriter-ээр text-ийг бичээд true буцаана уу.
        try (FileWriter fw = new FileWriter(filePath)) {
            fw.write(content);
            return true;
        } catch (IOException e) {
            return false;
        }
    
    }
}
