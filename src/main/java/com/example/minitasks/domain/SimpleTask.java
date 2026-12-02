package com.example.minitasks.domain;

import java.util.UUID;

public class SimpleTask {
    private final String id;
    private final String title;
    private boolean done;

    public SimpleTask(String title) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.done = false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
