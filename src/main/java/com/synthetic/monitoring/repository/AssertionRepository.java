package com.synthetic.monitoring.repository;

import com.synthetic.monitoring.model.entity.AssertionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AssertionRepository extends JpaRepository<AssertionEntity, UUID> {

    List<AssertionEntity> findByTestId(UUID testId);
}
