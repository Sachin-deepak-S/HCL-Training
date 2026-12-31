package day02;

public class Receptionist extends StaffMember {
    private final String desk;
    private final String shift;

    public Receptionist(int staffId, String fullName, int monthlySalary,
            String desk, String shift) {
        super(staffId, fullName, monthlySalary);
        this.desk = desk;
        this.shift = shift;
    }

    @Override
    protected String roleDetails() {
        return "Receptionist | desk: " + desk + " | shift: " + shift;
    }
}
