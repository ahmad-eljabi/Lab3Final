public class BuddyInfo {

    private String name;
    private String address;
    private int phoneNumber;

    public BuddyInfo(String address, int phoneNumber, String name) {
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.name = name;
    }
    public BuddyInfo() {
        this.address = "default address";
        this.phoneNumber = 0;
        this.name = "default name";
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }
    public static void main(String[] args) {
        BuddyInfo buddy1 = new BuddyInfo("1319 Fernwood Drive", 61389029, "Ahmad");
        System.out.println("Hello " + buddy1.getName());
    }
}