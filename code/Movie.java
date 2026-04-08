public class Movie {
    private String name;
    private String format;
    private double rating;
    //define objects
   
    public Movie(String name, String format, double rating) {
    this.name = name;
    this.format = format;
    this.rating = rating;
    }
    //constructor

    public Movie (Movie other) {
        this.name = other.name;
        this.format = other.format;
        this.rating = other.rating;
    }
    //copy constructor

    public String getName() {
        return name;
    }
    public String getFormat() {
        return format;
    }
    public double getRating() {
        return rating;
    }
    //getters

    public void setName(String name){
        this.name = name;
    }
    public void setFormat(String format){
        this.format = format;
    }
    public void setRating(double rating){
        this.rating = rating;
    }
    //setters

    public String toString() {
        return this.rating + "\t" + this.format + "\t\t" + this.name + "";
    }
    //to String

    
}
