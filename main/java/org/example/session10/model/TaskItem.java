package org.example.session10.model;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class TaskItem {
    private String id;

    @NotBlank(message = "Tiêu đề không để trống")
    @Size(min = 5, message = "Tiêu đề có ít nhất 5 ký tự")
    private String title;

    @NotNull(message = "Hạn hoàn thành không để trống")
    @Future(message = "Hạn hoàn thành phải là một ngày trong tương lai")
    private LocalDate deadline;

    @NotBlank(message = "Mức độ ưu tiên không để trống")
    @Pattern(regexp = "HIGH|MEDIUM|LOW", message = "Mức độ ưu tiên là Low, Medium hoặc High")
    private String priority;

    public TaskItem() {
    }

    public TaskItem(String id, String title, LocalDate deadline, String priority) {
        this.id = id;
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
