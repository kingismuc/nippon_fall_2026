import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
/**
 * Write a description of class GradeRegistry here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GradeRegistry
{
    private HashMap<String, Integer> scores;

    public GradeRegistry() {
        scores = new HashMap<>();
    }

    public void recordScore(String studentId, int score){
        if(studentId != null && score >= 0 && score <= 100){
            scores.put(studentId,score);
        }
    }

    public double calculateAverage(){
        double average = 0.0;
        if(scores.isEmpty()){
            return 0.0;
        }else{
            for(String key: scores.keySet()){
                average += scores.get(key);
            }
        }
        return average / scores.size();         

    }

    public void printAllGrades(){
        for(Map.Entry<String, Integer > entry : scores.entrySet()){
            System.out.println("ID: " + entry.getKey() + " -> Оноо " + entry.getValue());
        }
    }
}
