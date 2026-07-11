import java.util.*;

public class Dentist {

    private static final int MAX_WAITING_LIST_SIZE = 10;
    private int id;
    private String name;
    private String specialization;

    Queue<Patient> waitingList;

    public Dentist(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        waitingList=new ArrayDeque<>();
    }



    public int getMaxWaitingListSize(){
        return  MAX_WAITING_LIST_SIZE;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }


}
