
/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student
{
    private String name;
    private int age;
    private String school;
    private int grade;
    private String citizenship;
    private String phone;
    
    public Student(String name, int age, String school, int grade, String citizenship, String phone){
        this.name = name;
        this.age = age;
        this.school = school;
        this.grade = grade;
        this.citizenship = citizenship;
        this.phone = phone;
    }
    
    public String getName(){
        return name;
    }
    public String getSchool(){
        return school;
    }
    public String getCitizenship(){
        return citizenship;
    }
    public String getPhone(){
        return phone;
    }
    public int getAge(){
        return age;
    }
    public int getGrade(){
        return grade;
    }
    
    public String getNameInitials(){
        String[] parts = name.split(" ");
        String initials = "";
        for(String x : parts){
            initials = initials + x.charAt(0) + ".";
        }
        return initials;
    }
    
    @Override
    public String toString(){
        return String.format("%s | %d | Grade %d | %s", name, age, grade, school);
    }
    
    
    
}