import java.util.Scanner;
class Students{
    private String name;
    private int [] arr;

    public Students(String name, int[] arr) {
        this.name = name;
        this.arr = new int [5];
    }

    String getName(){
        return this.name;
    }

    void setArray(int [] arr){
        for(int i = 0 ; i < this.arr.length ; i++){
            this.arr[i] = arr[i];
        }
    }

    int calcAverage(){
        int sum = 0;
        int average;
        for(int i = 0 ; i < this.arr.length ; i++){
            sum += this.arr[i];
        }
        average = sum / 5;

        return average;
    }
}


public class GradedTask3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] marksStudent1 = new int [5];
        
        System.out.println("Enter name of the student 1 : ");
        String name = sc.next();

        for(int i = 0 ; i < marksStudent1.length ; i++){
            System.out.println("Enter marks for Subject " + (i + 1));
            int marks = sc.nextInt();
            marksStudent1[i] = marks;
        }


        Students s1 = new Students(name, marksStudent1);

        s1.setArray(marksStudent1);
        int avg1 = s1.calcAverage();

        System.out.println("Enter the name Student 2 : ");
        name = sc.next();
        
        System.out.println("Enter marks for Student 2 : ");

        int [] marksStudent2 = new int [5];

        for(int i = 0 ; i < marksStudent2.length ; i++){
            System.out.println("Enter marks for Subject : " + (i + 1));
            int marks = sc.nextInt();
            marksStudent2[i] = marks;
        }


        Students s2 = new Students(name, marksStudent2);

        s2.setArray(marksStudent2);
        int avg2 =s2.calcAverage();

        if(avg1 > avg2){
            System.out.println(s1.getName() + " has higher average");
        }
        else{
            System.out.println(s2.getName() + " has higher average");
        }

    }
}
