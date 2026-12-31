package day02;

public abstract class StaffMember {
    private final int staffId;
    private final String fullName;
    private final int monthlySalary;

    protected StaffMember(int staffId, String fullName, int monthlySalary) {
        this.staffId = staffId;
        this.fullName = fullName;
        this.monthlySalary = monthlySalary;
    }

    protected abstract String roleDetails();

    public void printProfile() {
        System.out.println(staffId + " | " + fullName + " | Rs " + monthlySalary
                + " per month | " + roleDetails());
    }
}
