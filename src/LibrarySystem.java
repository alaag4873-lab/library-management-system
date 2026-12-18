import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
public class LibrarySystem {
    public static ArrayList<LibraryItem > items=new ArrayList<>();
    public static void addItem(LibraryItem o){
        if(!isFound(o)){
            items.add(o);
        }
    }
    public static boolean isFound(LibraryItem o1){
        boolean flag=false;
        for(LibraryItem  s:items){
            if(s.getId().equals(o1.getId())){
                flag=true;
                break;
            }
        }
        return flag;
    }
    public static void borrowItem(LibraryItem o2){
        if(isFound(o2)&&o2.isAvailable()){
            o2.setAvailable(false);
            o2.setDueDate(LocalDate.now().plusDays(14));
        }
    }
    public static void returnItem(LibraryItem o3){
        if(isFound(o3)&&!o3.isAvailable()){
            o3.setAvailable(true);
            o3.setLateDate(Math.max(0, ChronoUnit.DAYS.between(o3.getDueDate(), LocalDate.now())));
        }
    }
    public static void displayBooks(){
        for(LibraryItem b:items){
            if(b instanceof Book)
                System.out.println(b.getName());
        }
    }
    public static void displayMagazine(){
        for(LibraryItem b:items){
            if(b instanceof Magazine)
                System.out.println(b.getName());
        }
    }
}
