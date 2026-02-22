import java.util.Scanner;
/**
 * Write a description of class Question5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question5
{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter a string");
        String str1 = input.next();
        
        System.out.println("Enter another string");
        String str2 = input.next();
        
        StringBuilder sb = new StringBuilder();        
        sb.append(str1).append(str2).append("#1");
        System.out.println(sb);
    }
}