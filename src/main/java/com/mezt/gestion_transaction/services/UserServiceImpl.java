/**
 * 
 */
package com.mezt.gestion_transaction.services;

/**
 * Description de la classe UserServiceImpl
 *@author meza
 *@since Apr 16, 2026
 */
import java.util.List;

import org.springframework.stereotype.Service;

import com.mezt.gestion_transaction.models.User;
import com.mezt.gestion_transaction.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    // Injection via constructeur (SOLID)
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(User user) {
    	return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}