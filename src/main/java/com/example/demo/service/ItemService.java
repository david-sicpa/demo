package com.example.demo.service;

import com.example.demo.model.Item;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ItemService {

    private final ConcurrentHashMap<Long, Item> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public Collection<Item> findAll() {
        return store.values();
    }

    public Optional<Item> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Item create(Item item) {
        long id = sequence.incrementAndGet();
        item.setId(id);
        store.put(id, item);
        return item;
    }

    public Optional<Item> update(Long id, Item item) {
        return Optional.ofNullable(store.computeIfPresent(id, (key, existing) -> {
            existing.setName(item.getName());
            existing.setDescription(item.getDescription());
            return existing;
        }));
    }

    public boolean delete(Long id) {
        return store.remove(id) != null;
    }
}
