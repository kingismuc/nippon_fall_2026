import java.util.ArrayList;
import java.util.Random;

public class PinGenerator {
    private Random rand;
    private ArrayList<String> generatedPins;

    public PinGenerator() {
        // TODO 1: rand болон generatedPins жагсаалтыг эхлүүлнэ үү
        rand = new Random();
        generatedPins = new ArrayList(); 
    }

    public String createPin(int length) {
        // TODO 2: length <= 0 бол "" буцаана.
        // Үгүй бол length удаа давтаж 0..9 санамсаргүй тоог текст рүү залгана.
        // Үүссэн кодыг generatedPins-д хадгалаад буцаана.
        if(length <= 0){
        return "";
        }
        String pin = "";
        for(int i = 0; i < length; ++i){
                  int digit = rand.nextInt(10);
                  pin = pin + digit;
                 }
        generatedPins.add(pin);
        return pin;
    }

    public boolean wasGenerated(String pin) {
        // TODO 3: generatedPins дотор pin байгаа эсэхийг .equals()-ээр шалгана уу
        if (pin == null){
            return false;
        }
        for(String gPin: generatedPins){
            if(gPin.equals(pin)){
                return true;
            }
        }
        return false;
    }

    public int getTotalGenerated() {
        return generatedPins.size();
    }
}