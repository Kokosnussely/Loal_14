import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrintManager {

    private static PrintManager instance;

    private final List<PrintJob> jobs = new ArrayList<>();
    private int freeId = 1;
    private String filePath = "jobs.txt";

    private PrintManager(){

    }

    public static synchronized PrintManager getInstance(){
        if (instance == null ){
            instance = new PrintManager();
        }
        return instance;
    }

    public PrintJob addJob(String filename, int pages, Priority priority){
        PrintJob job = new PrintJob(freeId++, filename, pages, priority);
        jobs.add(job);
        return job;
    }

    public boolean removeJob(int id){
        return jobs.removeIf(job -> job.getId() == id);
    }

    public List<PrintJob> getJobs() {
        return jobs;
    }

    public PrintJob getJob(int id) {
        for (PrintJob job : jobs) {
            if (job.getId() == id) {
                return job;
            }
        }
        return null;
    }

    public Status getStatus(int id) {
        PrintJob job = getJob(id);
        if (job == null) {
            return null;
        }
        return job.getStatus();
    }

    public void startJob(int id) {
        PrintJob job = getJob(id);
        if (job != null) job.setStatus(Status.IN_PROGRESS);
    }

    public void cancelJob(int id) {
        PrintJob job = getJob(id);
        if (job != null) job.setStatus(Status.CANCELLED);
    }

    public void setPriority(int id, Priority p) {
        PrintJob job = getJob(id);
        if (job != null) job.setPriority(p);
    }

    public void save() {
        try (FileWriter out = new FileWriter(filePath)) {
            for (PrintJob job : jobs) {
                out.write(job.getId() + ";" + job.getFileName() + ";"
                        + job.getPages() + ";" + job.getPriority() + ";" + job.getStatus() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Fehler beim Speichern: " + e.getMessage());
        }
    }

    public void load() {
        if (!new File(filePath).exists()){
            return;
        }
        jobs.clear();
        try (Scanner in = new Scanner(new FileReader(filePath))) {
            while (in.hasNextLine()) {
                String[] t = in.nextLine().split(";");
                int id = Integer.parseInt(t[0]);
                PrintJob job = new PrintJob(id, t[1], Integer.parseInt(t[2]), Priority.valueOf(t[3]));
                job.setStatus(Status.valueOf(t[4]));
                jobs.add(job);
                if (id >= freeId) freeId = id + 1;
            }
        } catch (IOException e) {
            System.out.println("Fehler beim Laden: " + e.getMessage());
        }
    }

}
