import java.util.Scanner;
class Atmmenu {
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
int choice;
do {
System.out.println("1.CHECK BALANCE");
System.out.println("2.WITHDRAW");
System.out.println("3.DEPOSIT");
System.out.println("4.EXIT");

System.out.println("ENTER CHOICE :");
choice=sc.nextInt();
switch(choice){

case 1:
System.out.println("BALANCE=10000");
break;

case 2:
System.out.println("WITHDRAW SELECTED");
break;

case 3:
System.out.println("DEPOSIT SELECTED");
break;

case 4:
System.out.println("THANK YOU BUJJI");
break;
 default:
System.out.println("INVALID CHOICE ");
}
}while(choice!=4);
sc.close();
}
}
