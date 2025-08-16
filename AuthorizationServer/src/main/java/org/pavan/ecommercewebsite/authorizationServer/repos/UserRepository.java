package org.pavan.ecommercewebsite.authorizationServer.repos;

import org.pavan.ecommercewebsite.authorizationServer.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    Optional<List<User>> findAllByUsername(String username);

    @Query("select u from User u where u.username=:username")
    Optional<User> findByUsername(@Param("username") String username);

}
