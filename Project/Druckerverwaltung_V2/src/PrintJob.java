import java.time.LocalDateTime;

public class PrintJob {
    private final int id;
    private final String fileName;
    private final int pages;
    private Priority priority;
    private Status status;
    private final LocalDateTime createdAt;

    public PrintJob(int id, String fileName, int pages, Priority priority) {
        this.id = id;
        this.fileName = fileName;
        this.pages = pages;
        this.priority = priority;
        this.status = Status.WAITING;          // jeder neue Auftrag wartet zuerst
        this.createdAt = LocalDateTime.now();  // Zeitpunkt der Erstellung
    }

    public int getId() { return id; }
    public String getFileName() { return fileName; }
    public int getPages() { return pages; }
    public Priority getPriority() { return priority; }
    public Status getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }


    public void setPriority(Priority priority) { this.priority = priority; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        return "#" + id + " " + fileName + " (" + pages + " S.) " + priority + " " + status;
    }
}