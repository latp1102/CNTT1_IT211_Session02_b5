package org.example.session02_b5.model;

import java.time.LocalDateTime;

public class WishHistory {
    private String wish;
    private String status;
    private String message;
    private LocalDateTime time;

    public WishHistory(String wish, String status, String message) {
        this.wish = wish;
        this.status = status;
        this.message = message;
        this.time = LocalDateTime.now();
    }

    public String getWish() { return wish; }
    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public LocalDateTime getTime() { return time; }
}
