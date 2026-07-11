import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Scanner;

public class Clinic {

    private ArrayList<Appointment> appointments = new ArrayList<>();
    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Dentist> dentists = new ArrayList<>();



    // Time Efficiency Analysis :
    // findPatientById(): O(n)
    // findDentistById(): O(n)
    // for looping through appointments : O(n)
    // other operations (if(...),.equals(...),get(i)) : O(1)
    // total time complexity: O(n)

    public void scheduleAppointment(int patientId, int dentistId, LocalDateTime dateTime){
        Patient patient = findPatientById(patientId);
        Dentist dentist = findDentistById(dentistId);

        if(patient == null || dentist == null){
            return;
        }

        for(int i = 0; i < appointments.size(); i++){
            Appointment a = appointments.get(i);

            if(a.getDentist().getId() == dentistId &&
                    a.getDateTime().equals(dateTime) &&
                    !a.getStatus().equals("canceled")){

                dentist.waitingList.offer(patient);
                return;
            }
        }

        Appointment newApp = new Appointment(patient, dentist, "scheduled", dateTime);
        appointments.add(newApp);
        patient.history.add(newApp);
    }


    // Time Efficiency Analysis :
    // findAppointmentById() : O(n)
    // for looping through appointments : O(n)
    // other operations (if(...),.equals(...),get(i), setStatus(...)) : O(1)
    // total time complexity: O(n)

    public void rescheduleAppointment(int appointmentId, LocalDateTime newDateTime){

        Appointment a = findAppointmentById(appointmentId);

        if(a == null || a.getStatus().equals("canceled")){
            return;
        }

        for(int i = 0; i < appointments.size(); i++){
            Appointment other = appointments.get(i);

            if(other.getDentist().getId() == a.getDentist().getId() &&
                    other.getDateTime().equals(newDateTime) &&
                    !other.getStatus().equals("canceled")){

                a.getDentist().waitingList.offer(a.getPatient());
                a.setStatus("canceled");
                return;
            }
        }

        a.setDateTime(newDateTime);
    }


    // Time Efficiency Analysis:
    // findAppointmentById() : O(n)
    // looping through appointments : O(n)
    // other operations (if, equals, get(i), setStatus, offer) : O(1)
    // total time complexity : O(n)

    public void cancelAppointment(int appointmentId){

        Appointment a = findAppointmentById(appointmentId);

        if(a == null){
            return;
        }

        a.setStatus("canceled");

        Patient next = a.getDentist().waitingList.poll();

        if(next != null){
            Appointment newApp = new Appointment(next, a.getDentist(), "scheduled", a.getDateTime(),appointmentId);
            appointments.add(newApp);
            next.history.add(newApp);
        }
    }

    // Time Efficiency Analysis:
    // findPatientById() : O(n)
    // other operations : O(1)
    // total time complexity : O(n)

    public ArrayList<Appointment> getPatientHistory(int patientId){
        Patient p = findPatientById(patientId);

        if(p == null){
            return new ArrayList<>();
        }
        return p.history;
    }

    // Additional core functionalities:
    public Patient findPatientById(int id){
        for(int i = 0; i < patients.size(); i++){
            Patient p = patients.get(i);
            if(id == p.getId()){
                return p;
            }
        }
        return null;
    }

    public Dentist findDentistById(int id){
        for(int i = 0; i < dentists.size(); i++){
            Dentist d = dentists.get(i);
            if(id == d.getId()){
                return d;
            }
        }
        return null;
    }

    public Appointment findAppointmentById(int id){
        for(int i = 0; i < appointments.size(); i++){
            Appointment app = appointments.get(i);
            if(id == app.getId()){
                return app;
            }
        }
        return null;
    }

    public Patient[] getWaitingList(int dentistId){

        Dentist d = findDentistById(dentistId);

        if(d==null || d.waitingList.isEmpty()){
            return new Patient[0];
        }

        Patient[] waitingList=new Patient[d.waitingList.size()];

        Queue<Patient> backup=new ArrayDeque<>();

        for(int i=0;i< waitingList.length;i++){
            Patient current= d.waitingList.poll();
            backup.offer(current);
            waitingList[i]=current;

        }

        while(!backup.isEmpty()){
            d.waitingList.offer(backup.poll());
        }

        return waitingList;

    }

    // Recursive Method:


    public boolean addToWaitingListRecursively(Patient patient, int dentistId ){


        Dentist d = findDentistById(dentistId);

        if(d==null){
            return false;
        }

        if(d.waitingList.size()<d.getMaxWaitingListSize()){
            d.waitingList.offer(patient);
            System.out.println(patient.getName() + " added to Dr. " + d.getName() + "'s waiting list.");
            return true;
        }
        else{

            System.out.println("Dr. " + d.getName() + "'s waiting list is full. Trying next dentist...");

            return addToWaitingListRecursively(patient,dentistId+1);
        }


    }

    public void addPatient(Patient patient){
        patients.add(patient);
    }
    public void addDentist(Dentist dentist){
        dentists.add(dentist);
    }

    public static void main (String[] args){

        Scanner input = new Scanner(System.in);
        Clinic clinic= new Clinic();
        int choice;

        do{
            System.out.println("1. Add Patient");
            System.out.println("2. Add Dentist");
            System.out.println("3. Schedule Appointment");
            System.out.println("4. Reschedule Appointment");
            System.out.println("5. Cancel Appointment");
            System.out.println("6. View Patient History");
            System.out.println("7. Add to Waiting List (Recursive)");
            System.out.println("8. View Waiting List");
            System.out.println("9. Find Patient by ID");
            System.out.println("10. Find Dentist by ID");
            System.out.println("11. Find Appointment by ID");
            System.out.println("0. Exit");
            System.out.println("Enter choice: ");

            choice= input.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter patient ID: ");
                    int patientId = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter patient name: ");
                    String patientName = input.nextLine();

                    System.out.print("Enter patient phone: ");
                    String phone = input.nextLine();

                    System.out.print("Enter patient age: ");
                    int age = input.nextInt();

                    clinic.addPatient(new Patient(patientId, patientName, phone, age));

                    System.out.println("Patient added successfully.");

                    break;

                case 2:
                    System.out.print("Enter dentist ID: ");
                    int dentistId = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter dentist name: ");
                    String dentistName = input.nextLine();

                    System.out.print("Enter specialization: ");
                    String specialization = input.nextLine();

                    clinic.addDentist(new Dentist(dentistId, dentistName, specialization));

                    System.out.println("Dentist added successfully.");

                    break;

                case 3:
                    System.out.print("Enter patient ID: ");
                    patientId = input.nextInt();

                    System.out.print("Enter dentist ID: ");
                    dentistId = input.nextInt();

                    System.out.print("Year: ");
                    int year = input.nextInt();

                    System.out.print("Month: ");
                    int month = input.nextInt();

                    System.out.print("Day: ");
                    int day = input.nextInt();

                    System.out.print("Hour: ");
                    int hour = input.nextInt();

                    System.out.print("Minute: ");
                    int minute = input.nextInt();

                    LocalDateTime dateTime =
                            LocalDateTime.of(year, month, day, hour, minute);

                    clinic.scheduleAppointment(patientId, dentistId, dateTime);

                    System.out.println("Appointment scheduled.");
                    break;

                case 4:
                    System.out.print("Enter appointment ID: ");
                    int appointmentId = input.nextInt();

                    System.out.print("New Year: ");
                    year = input.nextInt();

                    System.out.print("New Month: ");
                    month = input.nextInt();

                    System.out.print("New Day: ");
                    day = input.nextInt();

                    System.out.print("New Hour: ");
                    hour = input.nextInt();

                    System.out.print("New Minute: ");
                    minute = input.nextInt();

                    LocalDateTime newDate =
                            LocalDateTime.of(year, month, day, hour, minute);

                    clinic.rescheduleAppointment(appointmentId, newDate);

                    System.out.println("Appointment rescheduled.");
                    break;

                case 5:
                    System.out.print("Enter appointment ID: ");
                    appointmentId = input.nextInt();

                    clinic.cancelAppointment(appointmentId);

                    System.out.println("Appointment cancelled.");
                    break;

                case 6:
                    System.out.print("Enter patient ID: ");
                    patientId = input.nextInt();

                    System.out.println(clinic.getPatientHistory(patientId));
                    break;

                case 7:
                    System.out.print("Enter patient ID: ");
                    patientId = input.nextInt();

                    System.out.print("Enter dentist ID: ");
                    dentistId = input.nextInt();

                    Patient patient = clinic.findPatientById(patientId);

                    if(patient != null){
                        clinic.addToWaitingListRecursively(patient, dentistId);
                    }
                    else{
                        System.out.println("Patient not found.");
                    }

                    break;

                case 8:
                    System.out.print("Enter dentist ID: ");
                    dentistId = input.nextInt();

                    Patient[] waitingList = clinic.getWaitingList(dentistId);

                    System.out.println("Waiting List:");

                    for(int i = 0; i < waitingList.length; i++){
                        System.out.println(waitingList[i].getName());
                    }

                    break;

                case 9:
                    System.out.print("Enter patient ID: ");
                    patientId = input.nextInt();

                    System.out.println(clinic.findPatientById(patientId));
                    break;

                case 10:
                    System.out.print("Enter dentist ID: ");
                    dentistId = input.nextInt();

                    System.out.println(clinic.findDentistById(dentistId));
                    break;

                case 11:
                    System.out.print("Enter appointment ID: ");
                    appointmentId = input.nextInt();

                    System.out.println(clinic.findAppointmentById(appointmentId));
                    break;

                case 0:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }while(choice!=0);

    }




}