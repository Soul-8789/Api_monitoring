package com.synthetic.monitoring.repository;

import com.synthetic.monitoring.model.entity.RetryPolicyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RetryPolicyRepository extends JpaRepository<RetryPolicyEntity, UUID> {
}
