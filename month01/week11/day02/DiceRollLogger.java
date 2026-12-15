import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.io.PrintWriter;

public class DiceRollLogger {
    private Random rand;

    public DiceRollLogger() {
        // TODO 1: rand талбарыг шинэ Random() объектоор эхлүүлнэ үү
        rand = new Random();
    }

    public boolean logRolls(String filePath, int rollCount) throws IOException {
        if(filePath == null || rollCount <= 0){
            return false;
        }
        
        try(FileWriter fw = new FileWriter(filePath)){
        fw.write("RollNumber,FaceValue\n");
        for(int i = 1; i <= rollCount; ++i){
            int face = rand.nextInt(6) + 1;
            fw.write(i + "," + face + "\n");
            }
        return true;
        }
        catch(IOException io){
            return false;
        }
    }
        // TODO 2: filePath == null эсвэл rollCount <= 0 бол false буцаана уу.
        // TODO 3: FileWriter ашиглан эхлээд "RollNumber,FaceValue\n" толгойг,
        // дараа нь rollCount удаа 1..6 санамсаргүй тоо үүсгэж "i,face\n" хэлбэрээр бичнэ үү.

    }