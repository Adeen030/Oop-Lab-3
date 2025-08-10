import java.util.Scanner;
class Circle{
    private int radius;

    void setRadius(int r){
        this.radius = r;
    }

    int getRadius(){
        return this.radius;
    }

    void calcCircumference(){
        System.out.println("Area of circle is : " + (2.0*3.14*this.radius));
    }
}

class SolvedTask1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Circle c1 = new Circle();

        System.out.println("Enter the radius you want to set : ");

        int r = sc.nextInt();

        c1.setRadius(r);

        System.out.println("The radius of circle is : " + c1.getRadius());

        c1.calcCircumference();
    }



}