import java.util.Scanner;
class Rectangle{
    private int length;
    private int width;

    void setLength(int l){
        this.length = l;
    }

    int getLength(){
        return this.length;
    }

    void setWidth(int w){
        this.width = w;
    }

    int getWidth(){
        return this.width;
    }

    void calcArea(){
        System.out.println("Area of rectangle is : " + (this.length * this.width));
    }
}

public class SolvedTask2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Rectangle r1 = new Rectangle();

        System.out.println("Enter the length of the rectangle : ");
        int l = sc.nextInt();
        r1.setLength(l);

        System.out.println("Enter the width of rectangle : ");
        int w = sc.nextInt();
        r1.setWidth(w);

        System.out.println("The length of rectangle is : " + r1.getLength());

        System.out.println("The width of rectangle is : " + r1.getWidth());

        r1.calcArea();
    }    
}
