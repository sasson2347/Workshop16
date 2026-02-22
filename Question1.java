import java.util.Scanner;
/**
 * Write a description of class Question1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question1
{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter first string");
        String str1 = input.next();
        
        System.out.println("Enter second string");
        String str2 = input.next();
        
        System.out.println("Enter third string");
        String str3 = input.next();
        
        String strCom = str1.concat(str2);
        System.out.println("Concatenated String: "+strCom);
        
        System.out.println("Strings ="+strCom.equals(str3));
    }
}