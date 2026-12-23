package com.logitrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logitrack.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
