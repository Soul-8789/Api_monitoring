package com.synthetic.monitoring.repository;

import com.synthetic.monitoring.model.entity.HttpRequestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface HttpRequestRepository extends JpaRepository<HttpRequestEntity, UUID> {
}
