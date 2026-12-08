import java.util.HashMap;
import java.util.ArrayList;
/**
 * Write a description of class Dictionary here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Dictionary
{
    private HashMap<String, Integer>counts;
    private ArrayList<String> words;
    public Dictionary(){
        words = new ArrayList();
        counts = new HashMap<>();
    }
    public void add(String sentence){
        String sentenceWithoutSpace = sentence.trim();//uguulberiig hooson zaigui bolgono
        String[] parts = sentenceWithoutSpace.split("\\s+");
        for(int i=0; i<parts.length; i++){
            String word = parts[i].toLowerCase();//useg tomruulah jijgeruuleh 
            if(word.isEmpty()){
                continue;
            }
            Integer seen = counts.get(word);
            if (seen == null){
                counts.put(word, 1);
                words.add(word);
            }
            else{
                counts.put(word, seen +1);
            }
        }      
    }
    // tuhain ug heden udaa taarsan 
    public int count0f(String word){
        Integer seen = counts.get(word.toLowerCase());
        if (seen == null){
            return 0;
        }
        return seen;
        }
        //heden ylgaatai ug bna
    public int distinctWords(){
        return counts.size();
        
    }
    // buh ugiin niit too
    public int totalWords(){
        int total =0;
        for(String key: counts.keySet()){
            total = total + counts.get(key);
        }
        return total;
    }
}