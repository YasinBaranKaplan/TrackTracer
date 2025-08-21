import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class Task {
    private int id;
    private String description;
    private String status;
    private LocalDateTime createdDateTime;
    private LocalDateTime uptadedAt;

    public Task(int id, String description){
        this.id = id;
        this.description = description;
        this.status = "todo";
        this.createdDateTime = LocalDateTime.now();
        this.uptadedAt = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedDateTime() {
        return createdDateTime;
    }
    public void setCreatedDateTime(LocalDateTime createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public LocalDateTime getUptadetAt() {
        return uptadedAt;
    }
    public void setUptadetAt(LocalDateTime uptadetAt) {
        this.uptadedAt = uptadetAt;
    }

}
