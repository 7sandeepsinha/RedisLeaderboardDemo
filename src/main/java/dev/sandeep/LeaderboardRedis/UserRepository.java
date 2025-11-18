package dev.sandeep.LeaderboardRedis;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserScore, Long> {
    Optional<UserScore> findByUsername(String username);
}
