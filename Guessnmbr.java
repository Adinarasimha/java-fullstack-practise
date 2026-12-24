import java.util.Scanner;
class Guessnmbr{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
int number=5;
int guess;
do{
System.out.println("GUESS THE NUMBER:");
guess=sc.nextInt();
if(guess!=number){
System.out.println("TRY AGIAN BUJJI");
}
}while(guess!=number);
System.out.println("correct number");
}
}
