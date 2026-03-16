package za.ac.cput;

public class GraduateStudent extends Student{
    private boolean researchAssistant;
    private double stipend;

    private GraduateStudent(Builder builder) {
        this.studentId = builder.studentId;
        this.name = builder.name;
        this.researchAssistant = builder.researchAssistant;
        this.stipend = builder.stipend;
    }
    @Override
    public double calculateTuition() {
        double flatRate = 25000;
        return researchAssistant ? (flatRate - stipend) : flatRate;
    }
    @Override
    public String getStudentType() {
        return "Graduate Student";
    }
    @Override
    public void displayStudentDetails() {
        System.out.println("--- Graduate Student ---");
        System.out.println("Name: " + name + " | Assistant: " + researchAssistant);
        System.out.println("Final Tuition: R" + calculateTuition());
    }
    public static class Builder {
        private String studentId, name;
        private boolean researchAssistant;
        private double stipend;

        public Builder setInfo(String id, String name) {
            this.studentId = id;
            this.name = name;
            return this;
        }
        public Builder setAssistant(boolean isAssistant) {
            this.researchAssistant = isAssistant;
            return this;
        }
        public Builder setStipend(double stipend) {
            this.stipend = stipend;
            return this;
        }
        public GraduateStudent build() {
            return new GraduateStudent(this);
        }
    }
}
