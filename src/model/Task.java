package model;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class Task {
    private int id;
    private String title;
    private String description;
    private Priority priority;
    private Status status;
    private long createdAt;
    private long updatedAt;

    private static final DateTimeFormatter FMT =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm").withZone(ZoneId.systemDefault());

    public Task() {}

    public Task(int id, String title, String description, Priority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = Status.PENDING;
        long now = System.currentTimeMillis();
        this.createdAt = now;
        this.updatedAt = now;
    }

    // Getters
    public int getId()              { return id; }
    public String getTitle()        { return title; }
    public String getDescription()  { return description; }
    public Priority getPriority()   { return priority; }
    public Status getStatus()       { return status; }
    public long getCreatedAt()      { return createdAt; }
    public long getUpdatedAt()      { return updatedAt; }

    // Setters
    public void setId(int id)                   { this.id = id; }
    public void setTitle(String title)          { this.title = title; }
    public void setDescription(String desc)     { this.description = desc; }
    public void setPriority(Priority priority)  { this.priority = priority; }
    public void setStatus(Status status)        { this.status = status; }
    public void setCreatedAt(long createdAt)    { this.createdAt = createdAt; }
    public void setUpdatedAt(long updatedAt)    { this.updatedAt = updatedAt; }

    public void touchUpdatedAt() { this.updatedAt = System.currentTimeMillis(); }

    @Override
    public String toString() {
        String created = FMT.format(Instant.ofEpochMilli(createdAt));
        String updated = FMT.format(Instant.ofEpochMilli(updatedAt));
        return String.format(
            "[%d] %-30s | %-11s | %-4s | Created: %s | Updated: %s%n     %s",
            id, title, status.display(), priority.name(), created, updated, description
        );
    }
}
