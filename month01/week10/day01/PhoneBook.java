import java.util.HashMap;

/**
 * Write a description of class PhoneBook here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PhoneBook
{
    private HashMap<String, String> contacts;

    public PhoneBook(){
        // Todo 1: contacts талбарыг шинэ HashMap болгож үүсгэнэ үү
        contacts = new HashMap<>();
    }

    public void saveContact(String name, String phoneNumber){
        //Todo 2: saveContact гэдэг нэртэй menthod бичнэ үү
        //(String name, String phoneNumber) -> void
        // Хэрэв name болон phoneNumber хоёулаа null биш бол contacts дотор
        // тухайн нэрээр утасны дугаарыг хадгална (хэрэв нэр нь өмнө нь байсан бол шинэ дугаараар шинэчилнэ).
        if(name != null && phoneNumber != null){
            contacts.put(name , phoneNumber);
        }
        

    }
    // TODO 3: lookupNumber гэдэг нэртэй method бичнэ үү 
    // String -> String (name гэдэг параметр авна)
    // Хэрэв contacts дотор тухайн нэр байвал (containsKey) харгалзах утасны дугаарыг буцаана.
    //
    public String lookupNumber(String name){
        if(contacts.containsKey(name)){
            return contacts.get(name);
        }
        return "Contact not found";
    }
    public int getTotalContacts(){
        return contacts.size();
    }

}