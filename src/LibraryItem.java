import java.time.LocalDate;

public abstract class   LibraryItem {
    private String id;
    private String name;
    private boolean available=true;
    private LocalDate dueDate;
    private long lateDate;

    public LibraryItem(){
    }
    public LibraryItem(String name, String id){
        this.id=id;
        this.name=name;

    }

    public abstract String getDetails();
    public abstract double calculateLateFee(long daysLate);
    public long getLateDate() {
        return lateDate;
    }
    public void setLateDate(long lateDate) {
        this.lateDate = lateDate;
    }
    public boolean isAvailable() {
        return available;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }



}
