public class Magazine extends LibraryItem{
    public Magazine(){}
    public Magazine(String name, String id) {
        super(name, id);
    }

    public String getDetails(){
        return "Magazine Name = "+getName()+" ID = "+getId();
    }
    public  double calculateLateFee(long daysLate){
        return 10*daysLate;
    }

}
