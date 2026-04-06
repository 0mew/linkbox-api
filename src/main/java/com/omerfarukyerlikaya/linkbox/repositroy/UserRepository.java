package com.omerfarukyerlikaya.linkbox.repositroy;

import com.omerfarukyerlikaya.linkbox.auth.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity,Long> {

    Optional <UserEntity> findByEmail(String email);

    boolean existsByEmail(String email);

}
