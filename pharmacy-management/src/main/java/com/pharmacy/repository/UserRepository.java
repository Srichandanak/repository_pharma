/**
 * 
 */
package com.pharmacy.repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pharmacy.entity.User;

/**
 * 
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findUsername(String username);
	Boolean existsByUsername(String username);
}
