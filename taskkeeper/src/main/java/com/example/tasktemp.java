package com.example;

import java.time.LocalDate;
import java.util.Objects;

public class tasktemp {
    private final String title;
    private final LocalDate dueDate;
    private boolean completed;

    public tasktemp(String title, LocalDate dueDate) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("タスク名を入力してください");
        }

        this.title = title.trim();
        this.dueDate = Objects.requireNonNull(dueDate, "期限を指定してください");
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}