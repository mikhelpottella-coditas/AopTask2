package com.task.aoptask2.dao;

import com.task.aoptask2.entity.Officer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OfficerDao extends JpaRepository<Officer,Long> {
}
