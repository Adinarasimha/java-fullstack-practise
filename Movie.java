package com.adinarasimhaapplications;

public class Movie {
	
       int movieId;
       String movieName;
       String heroName;
       int availabelSeats;
       
       static String theaterName;
       static String managerName;
       
      void displayMovieDetails(){
    	   System.out.println("movieId   :" + movieId);
    	   System.out.println("movieName   :" + movieName);
    	   System.out.println("heroName  :" + heroName);
    	   System.out.println("available seats  :" + availabelSeats);
    	   
       }

       void bookseat() {
    	   if( availabelSeats>0) {
    		   availabelSeats --;
    		   System.out.println("one seat booked for "+ movieName);
    	   }else {
    		   System.out.println("no seats available "+movieName);
    	   }
    			   
    		   
    	   }
       static void displayTheaterDetails() {
    	   System.out.println("theaterName :"+ theaterName);
    	   System.out.println("managerName :"+ managerName);
    	   System.out.println();
    	   
       }
       static void changeManager(String newmanagerName) {
		   managerName = newmanagerName;
       }
	public static void main(String[] args) {
		Movie m1=new Movie();
		Movie m2=new Movie();
		
		
		m1.movieId=10;
		m1.movieName="SALAAR";
		m1.heroName="PRABHAS";
		m1.availabelSeats=100;
		
		m2.movieId=12;
		m2.movieName="KALKI";
		m2.heroName="PRABHAS";
		m2.availabelSeats=105;
		
		
		Movie.theaterName="INOX";
		Movie.managerName="RAMCHANDRA";
		
		Movie.displayTheaterDetails();
		
		m1.displayMovieDetails();
		m2.displayMovieDetails();
		
		m1.bookseat();
		m2.bookseat();
		
		System.out.println();
		m1.displayMovieDetails();
	m2.displayMovieDetails();
	Movie.changeManager("SURESH");
	
	Movie.displayTheaterDetails();
	}
	

}
