package com.example.demo.Repository;

import com.example.demo.Models.Userss;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UsersRepository extends JpaRepository<Userss, Long> {
    @Query(value = "select * from userss where email = :user_email", nativeQuery = true)
    Optional<Userss> findByEmail(@Param(value = "user_email") String user_email);


    //JPQL это специальный язык запроса
//    @Query(value = "select u from Userss u where u.email = :user_email")
//    Userss saveNewUser(@Param(value = "user_email") String user_email);

    //Спецификации JPA
}
