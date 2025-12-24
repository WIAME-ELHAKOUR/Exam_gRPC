package org.example.mediaserver.dao;

import org.example.mediaserver.entity.CreatorEntity;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class CreatorDao {
    private Map<String, CreatorEntity> creators = new HashMap<>();

    public CreatorDao() {
        // Initialisation avec quelques créateurs
        CreatorEntity creator1 = new CreatorEntity("1", "John Doe", "john@example.com");
        CreatorEntity creator2 = new CreatorEntity("2", "Xproce", "hirchoua.badr@gmail.com");
        creators.put(creator1.getId(), creator1);
        creators.put(creator2.getId(), creator2);
    }

    public CreatorEntity save(CreatorEntity creator) {
        if (creator.getId() == null || creator.getId().isEmpty()) {
            creator.setId(UUID.randomUUID().toString());
        }
        creators.put(creator.getId(), creator);
        return creator;
    }

    public Optional<CreatorEntity> findById(String id) {
        return Optional.ofNullable(creators.get(id));
    }

    public List<CreatorEntity> findAll() {
        return new ArrayList<>(creators.values());
    }
}
