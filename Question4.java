
/**
 * Write a description of class Question4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question4
{
    public static void main(String[] args){
        String str = "  This is  Question 4";
        String clean = str.trim();
        
        System.out.println(clean.toUpperCase());
        System.out.println(clean.toLowerCase());
        
        String[] words = clean.split("\\s+");
        StringBuilder sb = new StringBuilder();
        
        for(String word : words){
            String first = word.substring(0, 1).toUpperCase();
            String rest = word.substring(1).toLowerCase();
            
            sb.append(first).append(rest).append(" ");
        }
        System.out.println(sb);
    }
}