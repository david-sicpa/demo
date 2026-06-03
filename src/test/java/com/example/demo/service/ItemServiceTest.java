package com.example.demo.service;

import com.example.demo.model.Item;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class ItemServiceTest {

    private ItemService service;

    @BeforeEach
    void setUp() {
        service = new ItemService();
    }

    @Test
    void createAssignsIdAndStoresItem() {
        Item created = service.create(new Item(null, "Apple", "Red fruit"));

        assertThat(created.getId()).isNotNull();
        assertThat(service.findById(created.getId())).contains(created);
    }

    @Test
    void updateModifiesExistingItem() {
        Item created = service.create(new Item(null, "Old", "Old desc"));

        Optional<Item> updated = service.update(created.getId(), new Item(null, "New", "New desc"));

        assertThat(updated).isPresent();
        assertThat(updated.get().getName()).isEqualTo("New");
        assertThat(updated.get().getDescription()).isEqualTo("New desc");
    }

    @Test
    void updateReturnsEmptyWhenMissing() {
        assertThat(service.update(42L, new Item(null, "x", "y"))).isEmpty();
    }

    @Test
    void deleteRemovesItem() {
        Item created = service.create(new Item(null, "Tmp", null));

        assertThat(service.delete(created.getId())).isTrue();
        assertThat(service.findById(created.getId())).isEmpty();
    }

    @Test
    void deleteReturnsFalseWhenMissing() {
        assertThat(service.delete(123L)).isFalse();
    }

    @Test
    void findAllReturnsAllCreatedItems() {
        service.create(new Item(null, "a", null));
        service.create(new Item(null, "b", null));

        assertThat(service.findAll()).hasSize(2);
    }
}
