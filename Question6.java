import java.util.Scanner;
/**
 * Write a description of class Question6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question6
{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter a string");
        String str = input.next();
        
        StringBuilder sb = new StringBuilder();
        
        for(int i = str.length()-1; i >= 0; i--){
            sb.append(str.charAt(i));
        }
        
        System.out.println("Reversed String: "+sb.toString());
        
        if(str.equals(sb.toString())){
            System.out.println("String is palindrome");
        }
        else{
            System.out.println("String is not palindrome");
        }
    }
}