package woori_practice.demo.domain;

import java.time.LocalDateTime;

public class Todo {

    private Long id;
    private String content;
    private LocalDateTime createdAt;

    public Todo(Long id, String content, LocalDateTime createdAt) {
        this.id = id;
        this.content = content;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
