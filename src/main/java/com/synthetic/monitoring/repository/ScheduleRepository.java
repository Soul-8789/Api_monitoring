package com.synthetic.monitoring.repository;

import com.synthetic.monitoring.model.entity.ScheduleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ScheduleRepository extends JpaRepository<ScheduleEntity, UUID> {
}
