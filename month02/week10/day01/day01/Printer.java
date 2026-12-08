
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
    // toog untsug haaltand hiine
    public String print(int number){
        return "<" + number + ">";
    }
    //tekstiig times udaa dawtana 
    public String print(String text, int times){
        String result = "";
        for(int i=0; i<times; i++){
            result = result +text;
        }
            return result;
        }
        
}