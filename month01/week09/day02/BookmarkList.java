import java.util.ArrayList;

public class BookmarkList{
    private ArrayList<String> urls;
    // [] -> new [7];
    public BookmarkList(){
        urls = new ArrayList(); // ["google.com" , "apple.com" , ...] // 0 => google.com
    }
    
    public void addUrl(String url){
        // [1] = "Hi";
        if(url != null && !url.isEmpty()){
        urls.add(url);
        }
    }
    
    public String getUrl(int index){
        if(index >= 0 && index < urls.size()){
            return urls.get(index);
        }
        return null;
    }
    
    public int getCount(){
        return urls.size();
    }
}