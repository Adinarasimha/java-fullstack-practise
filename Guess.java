import java.util.Scanner;
class Guess{
public static void main(String[]args){
Scanner sc= new Scanner(System.in);
int number=555;
int guess;
do {
System.out.println("GUESS THE NUMBER DARLING");
guess=sc.nextInt();
if(guess!=number){
System.out.println("TRY AGAIN PAPAODU");
}
}while(guess!=number);
System.out.println("YAA U GOT IT BUJJI");
sc.close();
}
}