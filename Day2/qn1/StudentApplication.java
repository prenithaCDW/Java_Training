package qn1;
import java.util.*;
/** 
 * StudentApplication profile detials on name,age,score and roll number
 */
class Student {
    private static int count;
    String name;
    int age;
    private float[] scores;
    private int rollno;
    Student(){
        this.rollno=++count;
    }
    Student(String name, int age,float[] score){
        this.name=name;
        this.age=age;
        this.scores=score;
        this.rollno=++count;
    }
    /** 
     * @return String
     */
    String getName(){
        return name;
    }
    /** 
     * @param name
     */
    void setName(String name){
        this.name=name;
    }
    /** 
     * @return int
     */
    int getAge(){
        return age;
    }
    /** 
     * @param age
     */
    void setAge(int age){
        this.age=age;
    }
    /** 
     * @return int
     */
    float[] getScore(){
        return scores;
    }
    /** 
     * @param score
     */
    void setScore(float[] scores){
        this.scores=scores;
    }
    /** 
     * @return int
     */
    int rollno(){
        return rollno;
    }
    /** 
    * calculate sum
    */
    float total(){
        float sum=0;
        for(float s:scores){
            sum+=s;
        }
        return sum/(scores.length);
    }
    /** 
     * calaculating grades
     */
    void calculate()
    {
        double score=total();
        TreeMap<Double,String> map=new TreeMap<>();
        map.put(20.0,"U");
        map.put(40.0,"D");
        map.put(60.0,"C");
        map.put(80.0,"B");
        map.put(90.0,"A");
        if(score<0||score>100){
            System.out.println("Wrong Score");
            return;
        }
        Map.Entry<Double,String> entry=map.floorEntry(score);
        String grade=entry.getValue();
        if(grade!=null){
            System.out.println("Grade is "+grade);
        }
        else{
            System.out.println("Wrong Score");
        }
    }
    void report()
    {
        System.out.println("Name:"+name+"\nId:"+rollno+"\nAge:"+age+"\nScore"+total());
        calculate();
    }
}
class StudentApplication{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Student student2=new Student();
        System.out.println("Enter name: ");
        student2.setName(sc.next());
        System.out.println("Enter age: ");
        student2.setAge(sc.nextInt());
        System.out.println("Enter subject scores for the three subjects: ");
        float[] student2scores=new float[3];
        for(int i=0;i<3;i++)
        {
            student2scores[i]=sc.nextFloat();
        }
        student2.setScore(student2scores);
        student2.report();

        Student student=new Student("Preni",18,new float[]{76,81,77});
        student.report();
        sc.close();
    }
}
