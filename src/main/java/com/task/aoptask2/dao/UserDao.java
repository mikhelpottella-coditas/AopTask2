package com.task.aoptask2.dao;

import com.task.aoptask2.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDao extends JpaRepository<User,Long> {
    public User findByName(String name);
}
