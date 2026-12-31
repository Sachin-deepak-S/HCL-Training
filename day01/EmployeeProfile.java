package day01;

public final class EmployeeProfile {
    private String fullName;
    private int age;
    private String jobTitle;
    private String phoneNumber;

    public EmployeeProfile(String fullName, int age, String jobTitle, String phoneNumber) {
        setFullName(fullName);
        setAge(age);
        setJobTitle(jobTitle);
        setPhoneNumber(phoneNumber);
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Invalid age");
        }
        this.age = age;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void printDetails() {
        System.out.println("Full name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("Job title: " + jobTitle);
        System.out.println("Phone number: " + phoneNumber);
    }

    public static void main(String[] args) {
        EmployeeProfile manager = new EmployeeProfile("Meera", 35, "Manager", "01001");
        EmployeeProfile trainee = new EmployeeProfile("Arun", 21, "Trainee", "01002");
        manager.printDetails();
        trainee.printDetails();
    }
}
