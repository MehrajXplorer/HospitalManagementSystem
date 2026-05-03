import java.util.*;

class Patient {
    int id;
    String name;
    int age;
    String disease;

    Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }
}

class Doctor {
    int id;
    String name;
    String specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }
}

class Appointment {
    Patient patient;
    Doctor doctor;
    String date;

    Appointment(Patient p, Doctor d, String date) {
        this.patient = p;
        this.doctor = d;
        this.date = date;
    }
}

public class HospitalManagementSystem {

    static HashMap<Integer, Patient> patients = new HashMap<>();
    static HashMap<Integer, Doctor> doctors = new HashMap<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n🏥 Hospital Management System");
            System.out.println("1. Add Patient");
            System.out.println("2. Update Patient");
            System.out.println("3. View Patients");
            System.out.println("4. Add Doctor");
            System.out.println("5. View Doctors");
            System.out.println("6. Book Appointment");
            System.out.println("7. View Appointments");
            System.out.println("8. Exit");

            System.out.print("\nEnter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addPatient();
                case 2 -> updatePatient();
                case 3 -> viewPatients();
                case 4 -> addDoctor();
                case 5 -> viewDoctors();
                case 6 -> bookAppointment();
                case 7 -> viewAppointments();
                case 8 -> {
                    System.out.println("👋 Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addPatient() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        patients.put(id, new Patient(id, name, age, disease));
        System.out.println("✅ Patient added!");
    }

    static void updatePatient() {
        System.out.print("Enter Patient ID to update: ");
        int id = sc.nextInt();

        if (patients.containsKey(id)) {
            sc.nextLine();

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Disease: ");
            String disease = sc.nextLine();

            patients.put(id, new Patient(id, name, age, disease));
            System.out.println("🔄 Patient updated!");
        } else {
            System.out.println("❌ Patient not found!");
        }
    }

    static void viewPatients() {
        System.out.println("📋 Patient List:");
        for (Patient p : patients.values()) {
            System.out.println("ID: " + p.id + " | Name: " + p.name +
                    " | Age: " + p.age + " | Disease: " + p.disease);
        }
    }

    static void addDoctor() {
        System.out.print("Enter Doctor ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String spec = sc.nextLine();

        doctors.put(id, new Doctor(id, name, spec));
        System.out.println("✅ Doctor added!");
    }

    static void viewDoctors() {
        System.out.println("👨‍⚕️ Doctor List:");
        for (Doctor d : doctors.values()) {
            System.out.println("ID: " + d.id + " | Name: " + d.name +
                    " | Specialization: " + d.specialization);
        }
    }

    static void bookAppointment() {
        System.out.print("Enter Patient ID: ");
        int pid = sc.nextInt();

        System.out.print("Enter Doctor ID: ");
        int did = sc.nextInt();
        sc.nextLine();

        if (!patients.containsKey(pid) || !doctors.containsKey(did)) {
            System.out.println("❌ Invalid ID!");
            return;
        }

        System.out.print("Enter Date: ");
        String date = sc.nextLine();

        appointments.add(new Appointment(
                patients.get(pid),
                doctors.get(did),
                date
        ));

        System.out.println("📅 Appointment booked!");
    }

    static void viewAppointments() {
        System.out.println("📌 Appointments:");
        for (Appointment a : appointments) {
            System.out.println("Patient: " + a.patient.name +
                    " | Doctor: " + a.doctor.name +
                    " | Date: " + a.date);
        }
    }
}
