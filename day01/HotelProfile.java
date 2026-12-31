package day01;

public final class HotelProfile {
    private String hotelName;
    private int yearsInBusiness;
    private String category;
    private String contactNumber;

    public HotelProfile(String hotelName, int yearsInBusiness, String category, String contactNumber) {
        setHotelName(hotelName);
        setYearsInBusiness(yearsInBusiness);
        setCategory(category);
        setContactNumber(contactNumber);
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    public int getYearsInBusiness() {
        return yearsInBusiness;
    }

    public void setYearsInBusiness(int yearsInBusiness) {
        if (yearsInBusiness < 0) {
            throw new IllegalArgumentException("Invalid yearsInBusiness");
        }
        this.yearsInBusiness = yearsInBusiness;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void printDetails() {
        System.out.println("Hotel name: " + hotelName);
        System.out.println("Years in business: " + yearsInBusiness);
        System.out.println("Category: " + category);
        System.out.println("Contact number: " + contactNumber);
    }

    public static void main(String[] args) {
        HotelProfile hotel = new HotelProfile("Hill View", 8, "Business", "0451-000000");
        hotel.setCategory("Boutique");
        System.out.println(hotel.getHotelName() + " updated");
        hotel.printDetails();
    }
}
