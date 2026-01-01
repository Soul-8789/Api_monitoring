package com.synthetic.monitoring.repository;

import com.synthetic.monitoring.model.entity.SyntheticTestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SyntheticTestRepository extends JpaRepository<SyntheticTestEntity, UUID> {

    List<SyntheticTestEntity> findByEnabledTrue();
}
