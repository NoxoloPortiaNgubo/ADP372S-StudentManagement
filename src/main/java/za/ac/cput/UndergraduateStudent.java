package za.ac.cput;


import java.lang.module.ModuleDescriptor;

public class UndergraduateStudent extends Student {
    private int creditHours;
    private double scholarshipAmount;

    private UndergraduateStudent(ModuleDescriptor.Builder builder) {
        this.studentId = builder.studentId;
        this.name = builder.name;
        this.email = builder.email;
        this.department = builder.department;
        this.creditHours = builder.creditHours;
        this.scholarshipAmount = builder.scholarshipAmount;

    }

    @Override
    public double calculateTuition() {
        return (creditHours * 1200) - scholarshipAmount;
    }

    @Override
    public String getStudentType() {
        return "Undergraduate Student";
    }
    @Override
    public void displayStudentDetails() {
        System.out.println("--- Undergraduate Student ---");
        System.out.println("Name: " + name + " | Credits: " + creditHours);
        System.out.println("Total Tuition: R" + calculateTuition());
    }
    public static class Builder {
        private String studentId, name, email, department;
        private int creditHours;
        private double scholarshipAmount;

        public Builder setId(String id) { this.studentId = id; return this; }
        public Builder setName(String name) { this.name = name; return this; }
        public Builder setCredits(int credits) { this.creditHours = credits; return this; }
        public Builder setScholarship(double amount) { this.scholarshipAmount = amount; return this; }

        public UndergraduateStudent build() {
            return new UndergraduateStudent(this);
        }
    }
}