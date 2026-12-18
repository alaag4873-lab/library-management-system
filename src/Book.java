public class Book extends LibraryItem{
    private String author;


    public Book(){}
    public Book(String name, String id, String author) {
        super(name,id);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public String getDetails(){
        return "Book Name = "+getName()+ " Author Name = "+getAuthor()+" ID = "+getId();
    }
    public  double calculateLateFee(long daysLate){
        return 5*daysLate;
    }

}
