package com.examly.springapp.repository;

import com.examly.springapp.model.SocialConnection;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SocialConnectionRepository extends JpaRepository<SocialConnection, Long> {
    List<SocialConnection> findByUserId(Long userId);
    List<SocialConnection> findByFriendId(Long friendId);
}
