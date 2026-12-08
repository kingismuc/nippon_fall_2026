
/**
 * Write a description of class Person here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Person
{
    /// name private field байна
    private String name;
    // name - ийг байгуулагч функцээр авна
    public Person (String name){
        this.name = name;
    }
    // getName гэдэг name - ийг буцаадаг функц байна
    public String getName(){
        return name;
    }
    // describe гэдэг () -> String
    // Output : " Хүн : " + name;
    public String describe(){
        return "Хүн: " + getName();
    }
    
}