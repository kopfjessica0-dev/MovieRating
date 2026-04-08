public class Store {
    private Movie[] movies;

    public Store(){
        this.movies = new Movie[10];
    }
    //constructor

    public Movie getMovie(int index){
        return new Movie(this.movies[index]);
    }
    //get copy of movie

    public void setMovie(int index, Movie movie){
        this.movies[index] = new Movie(movie);
}
    //set a movie with a copy

    
public void printStore(){
    System.out.println("******************************MOVIE STORE*****************************");
 for (int i = 0; i < movies.length; i++){
    if (movies[i] != null){
        System.out.println(movies[i]);
    }
    }
 }
}