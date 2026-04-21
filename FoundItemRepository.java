package com.smartlostfound;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FoundItemRepository extends JpaRepository<FoundItem, Long> {
    List<FoundItem> findByItemNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(String keyword, String category);
}
