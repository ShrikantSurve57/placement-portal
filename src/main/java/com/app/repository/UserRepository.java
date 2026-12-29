package com.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.User;

//Repository : the layer that talks to the database. No SQL or implementation needed.
//Spring Data JPA creates a implementing class when the app starts.
//<User, Long> means : works on the user entity whose id type is Long
//Extending JpaRepository gives save(), findById(), findAll(), deleteById() for free
public interface UserRepository extends JpaRepository<User, Long> {
	// "Derived query" : Spring reads the method name and builds the query
	// write a method to user find by email id.
	// findByEmail -> select ... from users where email = ?
	// Optional = the user may not exist then the caller must handle that so that
	// avoid null pointer exception use optional
	Optional<User> findByEmail(String email); // user in login

	// write one method to return only true or false to chk user email exist or not
	boolean existsByEmail(String email); // used in registration to block duplicates
}
