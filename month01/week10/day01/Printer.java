
/**
 * Write a description of class Printer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Printer
{
    public String print(String text){
        return text;
    }
    
    public String print(int num){
        return "<" + num + ">";
    }
    public String print(String text , int num){
        String allText = "";
        for(int i = 0; i < num; ++i){
            allText += text;
        }
        return allText;
    }
}