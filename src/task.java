import java.util.PriorityQueue;
import java.util.Comparator;

class Patient {
    private String name;
    private int age;
    private int severity;

    public Patient(String name, int age, int severity) {
        this.name = name;
        this.age = age;
        this.severity = severity;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getSeverity() {
        return severity;
    }

    @Override
    public String toString() {
        return "Patient{Name='" + name +
                "', Age=" + age +
                ", Severity=" + severity + "}";
    }
}

class HospitalEmergencySystem {

    private PriorityQueue<Patient> queue;

    public HospitalEmergencySystem() {

        queue = new PriorityQueue<>(new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {

                if (p1.getSeverity() != p2.getSeverity()) {
                    return p2.getSeverity() - p1.getSeverity();
                }
                return p2.getAge() - p1.getAge();
            }
        });
    }

    public void addPatient(Patient p) {
        queue.add(p);
        System.out.println(p.getName() + " added successfully.");
    }

    public void treatPatient() {
        if (queue.isEmpty()) {
            System.out.println("No patients available");
            return;
        }

        Patient treated = queue.poll();
        System.out.println("Treating: " + treated);
    }

    public void viewNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("No patients available");
            return;
        }

        System.out.println("Next Patient: " + queue.peek());
    }

    public void displayAllPatients() {
        if (queue.isEmpty()) {
            System.out.println("No patients available");
            return;
        }

        PriorityQueue<Patient> temp =
                new PriorityQueue<>(queue);

        System.out.println("\nPatients in Priority Order:");

        while (!temp.isEmpty()) {
            System.out.println(temp.poll());
        }
    }
}

public class task {
    public static void main(String[] args) {

        HospitalEmergencySystem hospital =
                new HospitalEmergencySystem();

        hospital.addPatient(new Patient("Ali", 30, 7));
        hospital.addPatient(new Patient("Ahmed", 65, 9));
        hospital.addPatient(new Patient("Wali", 70, 9));
        hospital.addPatient(new Patient("Qasim", 25, 5));

        System.out.println();

        hospital.viewNextPatient();

        System.out.println();
        hospital.displayAllPatients();

        System.out.println();
        hospital.treatPatient();

        System.out.println();
        hospital.viewNextPatient();
    }
}