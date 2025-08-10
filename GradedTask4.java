import java.util.Scanner;
class HotDogStands{
    private String id;
    private int sold;

    public HotDogStands(String id, int sold) {
        this.id = id;
        this.sold = sold;
    }

    String getId(){
        return this.id;
    }

    void justSold(){
        this.sold += 1; 
    }

    void displaySale(){
        System.out.println("The hot dog stand for id Number : " + this.id + " sold " + this.sold + " HotDogs");
    }
}



public class GradedTask4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Id for Stand Number 1 : ");

        String id = sc.next();

        System.out.println("Enter the amount of hot dogs the stand Has Sold : ");
        
        int sold = sc.nextInt();

        HotDogStands s1 = new HotDogStands(id, sold);

        System.out.println("Enter the Id for Stand Number 2 : ");
        String id2 = sc.next();

        System.out.println("Enter the amount of hot dogs the stand Has Sold : ");
        int sold2 = sc.nextInt();
        HotDogStands s2 = new HotDogStands(id2, sold2);

        System.out.println("Enter the Id for Stand Number 3 : ");
        String id3 =sc.next();

        System.out.println("Enter the amount of hot dogs the stand Has Sold : ");
        int sold3 = sc.nextInt();
        HotDogStands s3 = new HotDogStands(id3, sold3);

        while (true) { 
            System.out.println("Enter the Id Number for the Stand You Want to Purchase Hot Dogs From : ");
            System.out.println("Enter 0 to exit the program : ");
            id =sc.next();

            if(id.equals(s1.getId())){
                s1.justSold();
            }

            else if(id.equals(s2.getId())){
                s2.justSold();
            }

            else if(id.equals(s3.getId())){
                s3.justSold();
            }

            else if(id.equals("0")){
                System.out.println("The Program Is Closing... ");
                break;
            }
            else{
                System.out.println("Invalid Id : ");
                System.out.println("Provide A Valid Id :");
            }
        }

        s1.displaySale();
        s2.displaySale();
        s3.displaySale();
    }
}
