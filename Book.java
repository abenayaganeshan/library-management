public class Book extends Item implements Myinterface {
    private String genre;

    public Book(String genre,String title,String author) {
        super(title,author);
        this.genre=genre;
    }
    @Override
    void display(){
        System.out.println("The book genre is : " + genre);
        System.out.println("The book title is : " + getTitle());
        System.out.println("The book author is : " + getAuthor());
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
   public void instructions(){
    System.out.println("Ensure you have a valid library membership");

    }
}
