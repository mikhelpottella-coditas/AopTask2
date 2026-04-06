package com.task.aoptask2.dao;

import com.task.aoptask2.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

@Repository
public interface ApplicationDao extends JpaRepository<Application,Long> {
}
