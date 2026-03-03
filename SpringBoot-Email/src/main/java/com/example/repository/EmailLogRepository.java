package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.EmailLog;

public interface EmailLogRepository extends JpaRepository<EmailLog, Integer> {

}
