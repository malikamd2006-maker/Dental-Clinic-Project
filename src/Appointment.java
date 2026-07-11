import java.time.LocalDateTime;

public class Appointment {

    private Patient patient;
    private Dentist  dentist;
    private String status;
    private int id;
    private LocalDateTime dateTime;

    private static int counter=0;

    public Appointment(Patient patient, Dentist dentist, String status, LocalDateTime dateTime, int id) {
        this.patient = patient;
        this.dentist = dentist;
        this.status = status;
        this.dateTime = dateTime;
        this.id=counter++;
    }

    public Appointment(Patient patient, Dentist dentist, LocalDateTime dateTime) {
        this.patient = patient;
        this.dentist = dentist;
        this.dateTime = dateTime;
        this.id=counter++;
    }

    public Appointment(Patient patient, Dentist dentist,String status, LocalDateTime dateTime) {
        this.patient = patient;
        this.dentist = dentist;
        this.status=status;
        this.dateTime = dateTime;
        this.id=counter++;
    }



    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Dentist getDentist() {
        return dentist;
    }

    public void setDentist(Dentist dentist) {
        this.dentist = dentist;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String toString() {
        return "Appointment ID: " + id +
                ", Patient: " + patient.getName() +
                ", Dentist: " + dentist.getName() +
                ", Status: " + status +
                ", Date: " + dateTime;
    }
}
