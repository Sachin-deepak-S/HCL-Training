package day02;

public class Doctor extends StaffMember {
    private final String department;
    private final String specialty;

    public Doctor(int staffId, String fullName, int monthlySalary,
            String department, String specialty) {
        super(staffId, fullName, monthlySalary);
        this.department = department;
        this.specialty = specialty;
    }

    @Override
    protected String roleDetails() {
        return "Doctor | department: " + department + " | specialty: " + specialty;
    }
}
