package com.example.usersmanagementsoftware.Repository;

import com.example.usersmanagementsoftware.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UsersRepository extends JpaRepository<Users,Integer> {


    Users findUsersById(Integer id);

    @Query("select u from Users u where u.username = ?1 AND u.password=?2")
    Users checkUsernameAndPassword(String username,String password);

    Users findByEmail(String email);

    List<Users> findAllByRoleIgnoreCase(String role);

    List<Users> findAllByAgeGreaterThanEqual(Integer age);
}
