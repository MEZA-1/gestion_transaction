/**
 * 
 */
package com.mezt.gestion_transaction.services;

/**
 * Description de la classe UserService
 *@author meza
 *@since Apr 16, 2026
 */
import java.util.List;

import com.mezt.gestion_transaction.models.User;

public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
}
