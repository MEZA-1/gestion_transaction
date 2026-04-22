/**
 * 
 */
package com.mezt.gestion_transaction.repository;

/**
 * Description de la classe UserRepository
 *@author meza
 *@since Apr 16, 2026
 */
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mezt.gestion_transaction.models.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
