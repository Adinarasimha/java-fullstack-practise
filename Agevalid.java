import java.util.Scanner;
class Agevalid{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int age;
        do{
            System.out.println("ENETR UR AGE PAPODU:");
            age=sc.nextInt();
            if(age>18&&age<=100){
                System.out.println("Invalid age try again");

            }
        }while(age>18&&age<=100);
        System.out.println("valid age");
        sc.close();
    }
}