package com.aera.auth.service;

import com.aera.auth.model.User;
import com.aera.auth.repository.UserDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    @Autowired
    UserDetailsRepository userDetailsRepository;

    public User getUsersList(String loginId, String projectId){

        return userDetailsRepository.findByLoginIdAndProjectId(loginId, projectId);

    }
}

