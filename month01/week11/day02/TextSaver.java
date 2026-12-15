import java.io.FileWriter;
import java.io.IOException;

public class TextSaver {
    
    public boolean saveText(String filePath, String content){
        
        if(filePath == null || content == null){
            return false;
        }
        try(FileWriter fw = new FileWriter(filePath)){
            fw.write(content);
            return true;
        }
        catch(IOException io){
            return false;
        }
    }
    /**
     * @Test
        public void testTextSaver() throws IOException {
            TextSaver saver = new TextSaver();
            Path file = tempDir.resolve("note.txt");
            
            assertTrue(saver.saveText(file.toString(), "Сайн байна уу"));
            assertEquals("Сайн байна уу", files.readString(file));
            assertFalse(saver.saveText(null, "Тест"));
        }
     */
    
}