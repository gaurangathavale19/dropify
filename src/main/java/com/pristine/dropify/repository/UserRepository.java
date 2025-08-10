package com.pristine.dropify.repository;

import com.pristine.dropify.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT a FROM User a WHERE a.flatNo = :flatNo")
    User findByFlatNo(@Param("flatNo") String flatNo);

    @Query("SELECT a FROM User a WHERE a.userId = :userId")
    User findUser(@Param("userId") Long userId);
}
