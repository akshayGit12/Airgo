package com.airgo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airgo.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
