package com.synthetic.monitoring.repository;

import com.synthetic.monitoring.model.entity.ExecutionResultEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ExecutionResultRepository extends JpaRepository<ExecutionResultEntity, UUID> {

    List<ExecutionResultEntity> findTop10ByTestIdOrderByExecutedAtDesc(UUID testId);
}
