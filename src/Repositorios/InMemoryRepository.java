package Repositorios;

import java.util.*;

public class InMemoryRepository<T> {
    private final Map<Long, T> storage = new HashMap<>();
    private long nextId = 1;

    public T save(T entity) {
        try {
            // Usamos reflexión para setear el id si tiene un campo 'id'
            var field = entity.getClass().getDeclaredField("id");
            field.setAccessible(true);
            if (field.get(entity) == null) {
                field.set(entity, nextId++);
            }
        } catch (NoSuchFieldException | IllegalAccessException e) {
            // Ignorar si no tiene id
        }
        storage.put(nextId - 1, entity);
        return entity;
    }

    public Optional<T> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void deleteById(Long id) {
        storage.remove(id);
    }

    public void deleteAll() {
        storage.clear();
    }
}


