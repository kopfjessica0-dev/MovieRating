import java.util.*;

public class Main {
    public static void main(String[] args){

            Store store = new Store();


    	 store.setMovie(0,  new Movie("The Shawshank Redemption", "BlueRay", 9.2));
         store.setMovie(1, new Movie("The Godfather", "BlueRay", 9.1));
         store.setMovie(2, new Movie("The Godfather: Part II", "DVD", 9.0));
         store.setMovie(3, new Movie("12 Angry Men", "DVD",8.9));
         store.setMovie(4, new Movie("The Dark Knight", "BlueRay", 9.0));
         store.setMovie(5, new Movie("Schindler's List", "DVD", 8.9));
         store.setMovie(6, new Movie("The Lord of the Rings: The Return of the King", "BlueRay", 8.9));
         store.setMovie(7, new Movie("Pulp Fiction", "DVD", 8.8));
         store.setMovie(8, new Movie("The Good, the Bad and the Ugly", "DVD", 8.8));
         store.setMovie(9, new Movie("The Lord of the Rings: The Fellowship of the Ring", "DVD", 8.8));

            // fill array with movies

        Scanner scan = new Scanner(System.in);
         
        String userChoice = "continue";

        while (userChoice.equals("continue")){
             store.printStore();

             System.out.print("Please choose an integer between 0 - 9: ");
                int choice = scan.nextInt();

             Movie movie = store.getMovie(choice);

             System.out.print("Set a new rating for " + movie.getName() + ": ");
                double newRating = scan.nextDouble();

             movie.setRating(newRating);
             store.setMovie(choice, movie);
             store.printStore();

             System.out.println("To edit another rating, type: 'continue'");
             userChoice = scan.next();

        }
scan.close();

        }
    }
    //print movies
