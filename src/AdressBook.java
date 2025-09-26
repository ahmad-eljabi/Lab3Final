import java.util.ArrayList;

public class AdressBook
{
    private ArrayList<BuddyInfo> AdressBook;
    public AdressBook()
    {
        AdressBook = new ArrayList<>();
    }
    public void addBuddy(BuddyInfo buddy){
        AdressBook.add(buddy);
    }

    public void removeBuddy(BuddyInfo buddy){
        AdressBook.remove(buddy);
    }

    public static void main(String[] args) {
        System.out.println("AddressBook");
        BuddyInfo budd1 = new BuddyInfo("111 carlingWood", 123, "ahmad");
        AdressBook adressBook1 = new AdressBook();
        adressBook1.addBuddy(budd1);
        adressBook1.removeBuddy(budd1);
        adressBook1.addBuddy(budd1);
        System.out.println("adressBook1");
        System.out.println("adressBook2");
    }
}
