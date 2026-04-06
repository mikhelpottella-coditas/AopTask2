package com.task.aoptask2.dao;

import com.task.aoptask2.entity.Administrator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AdministratorDao extends JpaRepository<Administrator, Long> {
}
