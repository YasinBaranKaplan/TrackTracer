import java.util.List;
import java.util.Scanner;

public class TaskTracker {
    public static void main(String[] args) {
        List<Task> tasks = TaskStorage.laodTasks();

        if (args.length == 0) {
            System.out.println("Kullanım:");
            System.out.println("  add \"görev açıklaması\"");
            System.out.println("  list");
            System.out.println("  update <id> \"yeni açıklama\"");
            System.out.println("  status <id> <todo|in-progress|done>");
            System.out.println("  delete <id>");
            return;
        }

        String command = args[0];

        switch (command) {
            case "add" -> {
                if (args.length < 2) {
                    System.out.println("Lütfen görev açıklaması girin.");
                    return;
                }
                int newId = tasks.size() == 0 ? 1 : tasks.get(tasks.size() - 1).getId() + 1;
                Task task = new Task(newId, args[1]);
                tasks.add(task);
                System.out.println("Görev eklendi: " + task.getDescription());
            }

            case "list" -> {
                if (tasks.isEmpty()) {
                    System.out.println("Hiç görev yok.");
                } else {
                    for (Task t : tasks) {
                        System.out.println(t.getId() + " - " + t.getDescription() + " [" + t.getStatus() + "]");
                    }
                }
            }

            case "update" -> {
                if (args.length < 3) {
                    System.out.println("Kullanım: update <id> \"yeni açıklama\"");
                    return;
                }
                int id = Integer.parseInt(args[1]);
                String newDesc = args[2];
                Task found = tasks.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
                if (found != null) {
                    found.setDescription(newDesc);
                    System.out.println("Görev güncellendi: " + id);
                } else {
                    System.out.println("Görev bulunamadı: " + id);
                }
            }

            case "status" -> {
                if (args.length < 3) {
                    System.out.println("Kullanım: status <id> <todo|in-progress|done>");
                    return;
                }
                int id = Integer.parseInt(args[1]);
                String newStatus = args[2];
                Task found = tasks.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
                if (found != null) {
                    found.setStatus(newStatus);
                    System.out.println("Durum güncellendi: " + id + " -> " + newStatus);
                } else {
                    System.out.println("Görev bulunamadı: " + id);
                }
            }

            case "delete" -> {
                if (args.length < 2) {
                    System.out.println("Kullanım: delete <id>");
                    return;
                }
                int id = Integer.parseInt(args[1]);
                boolean removed = tasks.removeIf(t -> t.getId() == id);
                if (removed) {
                    System.out.println("Görev silindi: " + id);
                } else {
                    System.out.println("Görev bulunamadı: " + id);
                }
            }

            default -> System.out.println("Bilinmeyen komut: " + command);
        }

        // Her işlemden sonra JSON dosyasına kaydet
        TaskStorage.saveTasks(tasks);
    }
}
