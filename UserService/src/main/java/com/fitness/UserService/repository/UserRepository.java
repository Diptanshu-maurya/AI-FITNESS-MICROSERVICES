package com.fitness.UserService.repository;

import com.fitness.UserService.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,String> {
     Boolean existsByEmail(String email);

  //  Boolean existsByUserId(String userId);

    User findByEmail(String email);


}
