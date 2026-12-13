package InherPolyEncapTasks.HospitalManagementSystem;

public class DoctorTask1 {

    private int doctorId;
    private String doctorName;
    private String specialization;

    public DoctorTask1(int doctorId, String doctorName, String specialization) {

        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialization = specialization;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void displayDetails() {

        System.out.println("Doctor ID       : " + doctorId);
        System.out.println("Doctor Name     : " + doctorName);
        System.out.println("Specialization  : " + specialization);
    }
}

class Surgeon extends DoctorTask1 {

    private String surgeryType;
    private int yearsOfExperience;

    public Surgeon(int doctorId, String doctorName,
            String specialization, String surgeryType,
            int yearsOfExperience) {

        super(doctorId, doctorName, specialization);

        this.surgeryType = surgeryType;
        this.yearsOfExperience = yearsOfExperience;
    }
    
    @Override
    public void displayDetails() {

        super.displayDetails();
        System.out.println("Surgery Type    : " + surgeryType);
        System.out.println("Experience      : " + yearsOfExperience + " Years");
    }
    
    public static void main(String[] args) {

        Surgeon s = new Surgeon(101, "Dr. Ravi","General Surgery", "Heart Surgery", 12);

        s.displayDetails();
    }
}




