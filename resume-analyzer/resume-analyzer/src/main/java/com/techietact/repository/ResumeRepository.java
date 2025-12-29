package com.techietact.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techietact.entity.ResumeEntity;

public interface ResumeRepository extends JpaRepository<ResumeEntity, Long> {

}
