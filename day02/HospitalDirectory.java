package day02;

public class HospitalDirectory {
    public static void main(String[] args) {
        StaffMember[] staff = {
            new Doctor(11, "Divya", 95000, "Medicine", "Neurology"),
            new Nurse(12, "Kavin", 38000, "ICU", "Evening"),
            new Receptionist(13, "Priya", 26000, "Admissions", "Morning")
        };

        for (StaffMember member : staff) {
            member.printProfile();
        }
    }
}
