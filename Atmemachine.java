import java.util.Scanner;
class Atmmachine{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int choice;
        do {
            System.out.println("1.check balance");
            System.out.println("2.withdraw");
            System.out.println("3.deposit");
            System.out.println("4.exit");

            System.out.println("ENTER CHOICE :");
            choice =sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("BALANCE=100000");
                    break;
                case 2:
                    System.out.println("withdrawal selected");
                    break;
                case 3:
                    System.out.println("deposit selected");
                    break;

                case 4:
                    System.out.println("THANK YOU SO MUCH");
                    break;
                default:
                    System.out.println("INVALID CHOICE");    
            }   

        }while(choice!=4);
        sc.close();1
    }
}
