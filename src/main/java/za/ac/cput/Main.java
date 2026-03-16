package za.ac.cput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        UndergraduateStudent undergrad = new UndergraduateStudent.Builder()
                .setId("2026-UG-01")
                .setName("Lindiwe Zulu")
                .setCredits(15)
                .setScholarship(2500.00)
                .build();

        GraduateStudent grad = new GraduateStudent.Builder()
                .setInfo("2026-GR-05", "Sipho Kumalo")
                .setAssistant(true)
                .setStipend(5000.00)
                .build();

        System.out.println("--- University Student Management System ---");
        undergrad.displayStudentDetails();
        grad.displayStudentDetails();

        }
    }

