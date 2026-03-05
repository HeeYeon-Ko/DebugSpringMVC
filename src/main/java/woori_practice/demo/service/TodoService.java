package woori_practice.demo.service;

import woori_practice.demo.dao.TodoDao;
import woori_practice.demo.domain.Todo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoDao todoDao;

    public TodoService(TodoDao todoDao) {
        this.todoDao = todoDao;
    }

    public List<Todo> getAllTodos() {
        return todoDao.findAll();
    }

    public void addTodo(String content) {
        if (content == null || content.trim().isEmpty()) {
            return;
        }
        todoDao.save(content.trim());
    }

    public void deleteTodo(Long id) {
        todoDao.deleteById(id);
    }
}
