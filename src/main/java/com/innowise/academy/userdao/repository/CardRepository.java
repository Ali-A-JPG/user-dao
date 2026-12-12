package com.innowise.academy.userdao.repository;

import com.innowise.academy.userdao.model.entity.CardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

public interface CardRepository extends JpaRepository<CardEntity, Long>,
        JpaSpecificationExecutor<CardEntity> {
    List<CardEntity> findAllByUserId(Long userId);

    long countByUserId(Long userId);
    @Transactional
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = " UPDATE cards SET active = :active WHERE id = :id", nativeQuery = true)
    int updateActiveStatus(@Param("id") Long id,
                           @Param("active") boolean active);
}
