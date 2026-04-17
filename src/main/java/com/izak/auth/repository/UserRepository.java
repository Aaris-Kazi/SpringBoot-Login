package com.izak.auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.izak.auth.entity.UserEntity;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    
    @Query("SELECT u from UserEntity u where u.email = ?1")
    public Optional<UserEntity> findUsersByEmail(String email);

    @Query("SELECT u from UserEntity u where u.email = ?1 and u.password = ?2")
    public Optional<UserEntity> findUserByEmailAndPassword(String email, String password);
    
    @Query("SELECT u from UserEntity u where u.username = ?1 and u.password = ?2")
    public Optional<UserEntity> findUserByUsernameAndPassword(String username, String password);
    
}
