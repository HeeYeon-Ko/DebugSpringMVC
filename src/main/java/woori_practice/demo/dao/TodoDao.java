package woori_practice.demo.dao;

import woori_practice.demo.domain.Todo;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class TodoDao {

    private final Map<Long, Todo> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public TodoDao() {
        save("스프링 MVC 흐름 복습하기");
        save("DispatcherServlet 역할 정리하기");
    }

    public List<Todo> findAll() {
        return store.values().stream()
                .sorted(Comparator.comparing(Todo::getId).reversed())
                .collect(Collectors.toList());
    }

    public Todo save(String content) {
        Long id = sequence.incrementAndGet();
        Todo todo = new Todo(id, content, LocalDateTime.now());
        store.put(id, todo);
        return todo;
    }

    public void deleteById(Long id) {
        store.remove(id);
    }
}
