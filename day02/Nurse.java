package day02;

public class Nurse extends StaffMember {
    private final String ward;
    private final String shift;

    public Nurse(int staffId, String fullName, int monthlySalary,
            String ward, String shift) {
        super(staffId, fullName, monthlySalary);
        this.ward = ward;
        this.shift = shift;
    }

    @Override
    protected String roleDetails() {
        return "Nurse | ward: " + ward + " | shift: " + shift;
    }
}
