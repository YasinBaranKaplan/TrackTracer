import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TaskStorage {
    private final static String FILE_NAME = "tasks.json";

    public static List<Task> laodTasks() {
        List<Task> tasks = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (file.exists()) {
            return tasks;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            StringBuilder jsonBuilder = new StringBuilder();
            String line;
            while ((line =reader.readLine()) != null){
                jsonBuilder.append(line);
            }
            String json = jsonBuilder.toString().trim();
            if (json.isEmpty() || json.equals("[]")) {
                return tasks;
            }

            json = json.substring(1, json.length() - 1);
            String[] items = json.split("\\},\\{");
            for (String item : items) {
                String obje = item.replace("{","").replace("}","");
                String[] fields = obje.split(",");

                int id = 0;
                String description = "";
                String status = "";
                LocalDateTime createdAt = LocalDateTime.now();
                LocalDateTime updatedAt = LocalDateTime.now();

                for (String field : fields) {
                    String[] keyV = field.split(":",2);
                    String key = keyV[0].replace("\"", "").trim();
                    String value = keyV[1].replace("\"", "").trim();

                    switch (key){
                        case "id" -> id = Integer.parseInt(value);
                        case "description" -> description = value;
                        case "status" -> status = value;
                        case "created_at" -> createdAt = LocalDateTime.parse(value);
                        case "updated_at" -> updatedAt = LocalDateTime.parse(value);
                    }
                }

                Task task = new Task(id,description);
                task.setStatus(status);
                task.setCreatedDateTime(createdAt);
                task.setUptadetAt(updatedAt);

                tasks.add(task);

            }

        }catch (Exception e){
            System.out.println("Dosya okuma hatası yakalandı "+e.getMessage());
        }
        return tasks;
    }
    public static void saveTasks(List<Task> tasks) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write("[");
            for (int i = 0; i < tasks.size(); i++) {
                Task t = tasks.get(i);
                writer.write("{");
                writer.write("\"id\":" + t.getId() + ",");
                writer.write("\"description\":\"" + t.getDescription() + "\",");
                writer.write("\"status\":\"" + t.getStatus() + "\",");
                writer.write("\"createdAt\":\"" + t.getCreatedDateTime() + "\",");
                writer.write("\"updatedAt\":\"" + t.getUptadetAt() + "\"");
                writer.write("}");
                if (i < tasks.size() - 1) {
                    writer.write(",");
                }
            }
            writer.write("]");
        } catch (IOException e) {
            System.out.println("Dosya yazma hatası: " + e.getMessage());
        }
    }

}
