package com.task.aoptask2.service;

import com.task.aoptask2.dao.UserDao;
import com.task.aoptask2.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserDao userDao;



    @Override
    public User loadUserByUsername(String username) throws UsernameNotFoundException {
        return userDao.findByName(username);
    }
}
