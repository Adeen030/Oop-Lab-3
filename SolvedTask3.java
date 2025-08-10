import java.util.Scanner;
class Point{
    private int x;
    private int y;

    void setX(int x){
        this.x = x;
    }

    int getX(){
        return this.x;
    }

    void setY(int y){
        this.y = y;
    }

    int getY(){
        return this.y;
    }

    void display(){
        System.out.println("X coordinate is : " + this.x);

        System.out.println("Y coordinate is : " + this.y);
    }

    void movePoint(int a , int b){
        this.x = a + x;

        this.y = a + y;
    }
}

public class SolvedTask3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Point p1 = new Point();

        System.out.println("Enter X coordinate : ");
        int x = sc.nextInt();
        p1.setX(x);

        System.out.println("Enter Y coordinate : ");
        int y = sc.nextInt();
        p1.setY(y);

        System.out.println("Before Calling the move Point method the values are : ");
        p1.display();

        System.out.println("Enter the value you want to move X coordinate by : ");
        int a = sc.nextInt();

        System.out.println("Enter the value you want ot move Y coordinate by : ");
        int b = sc.nextInt();

        System.out.println("After calling the move Point method the values are : ");
        p1.movePoint(a, b);
        p1.display();
    }    
}
