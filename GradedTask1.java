import java.util.Scanner;
class Marks{
    private int marks1;
    private int marks2;
    private int marks3;

    void setMarks1(int m1){
        this.marks1 = m1;
    }

    int getMarks1(){
        return this.marks1;
    }

    void setMarks2(int m2){
        this.marks2 = m2;
    }

    int getMarks2(){
        return this.marks2;
    }

    void setMarks3(int m3){
        this.marks3 = m3;
    }

    int gerMarks3(){
        return this.marks3;
    }

}


public class GradedTask1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Marks s1 = new Marks();

        System.out.println("Enter marks in Subject 1 : ");
        int m1 = sc.nextInt();
        s1.setMarks1(m1);

        System.out.println("Enter marks in Subject 2 : ");
        int m2 = sc.nextInt();
        s1.setMarks2(m2);

        System.out.println("Enter marks in Subject 3 : ");
        int m3 = sc.nextInt();
        s1.setMarks3(m3);

        System.out.println("Marks in Subject 1 : " + s1.getMarks1());

        System.out.println("Marks in Subject 2 : " + s1.getMarks2());

        System.out.println("Marks in Subject 3 : " + s1.gerMarks3());
    }    
}
