
/**
 * Write a description of class WaitingLine here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaitingLine
{
    private String[] queque;
    private int count;
    public WaitingLine(int maxCapacity){
        if(maxCapacity <= 0){
        maxCapacity = 1;
    }
        queque = new String[maxCapacity];
        count = 0;
    }
    public boolean join(String name){
        if (name != null && count < queque.length){
            queque[count] = name;
            count++;
            return true;
        }
        return false;
    }
    public String serveNext(){
        if(count == 0){
            return null;
        }
        String temp = queque[0];
        for(int i = 0; i < count - 1; ++i){
            queque[i] = queque[i + 1];
        }
        queque[count -1] = null;
        count--;
        return temp;
    }
    public int getWaitingCount(){
        int count = 0;
        for(int i = 0; i < queque.length; ++i){
        if(queque[i] != null){
            count++;
        }
    }
    return count;
    }
}