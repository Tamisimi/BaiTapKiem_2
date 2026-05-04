package org.example.miniproject.repository;

import org.example.miniproject.model.GameItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameItemRepository extends JpaRepository<GameItem, Long> {
    Page<GameItem> findAll(Pageable pageable);
}
