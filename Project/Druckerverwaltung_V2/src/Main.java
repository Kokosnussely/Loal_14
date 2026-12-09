public class Main {
    public static void main(String[] args) {
        // Singleton-Test
        PrintManager a = PrintManager.getInstance();
        PrintManager b = PrintManager.getInstance();
        System.out.println("Gleiches Objekt? " + (a == b)); // true

        // Jobs anlegen
        PrintJob j1 = a.addJob("Hausuebung.pdf", 3, Priority.NORMAL);
        PrintJob j2 = a.addJob("Foto.png", 1, Priority.HIGH);
        PrintJob j3 = b.addJob("Bericht.docx", 12, Priority.LOW);

        System.out.println("\nAlle Jobs:");
        for (PrintJob j : a.getJobs()) {
            System.out.println("  " + j);
        }



        // Job holen und Status abfragen
        System.out.println("\nJob " + j1.getId() + ": " + a.getJob(j1.getId()));
        System.out.println("Status: " + a.getStatus(j1.getId())); // WAITING

        // Starten
        a.startJob(j1.getId());
        System.out.println("Nach startJob: " + a.getStatus(j1.getId())); // IN_PROGRESS

        // Abbrechen
        a.cancelJob(j2.getId());
        System.out.println("Nach cancelJob: " + a.getStatus(j2.getId())); // CANCELLED

        // Prioritaet aendern
        a.setPriority(j3.getId(), Priority.URGENT);
        System.out.println("Neue Prio: " + a.getJob(j3.getId()).getPriority()); // URGENT

        // Speichern
        a.save();

        // Entfernen
        System.out.println("\nremoveJob(j3): " + a.removeJob(j3.getId())); // true
        System.out.println("removeJob(999): " + a.removeJob(999));       // false
        System.out.println("Anzahl Jobs: " + a.getJobs().size());        // 2

        // Laden
        a.load();
        System.out.println("Nach load: " + a.getJobs().size() + " Jobs");


    }
}