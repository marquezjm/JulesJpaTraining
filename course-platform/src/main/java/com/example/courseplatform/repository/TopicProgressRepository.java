package com.example.courseplatform.repository;

import com.example.courseplatform.model.TopicProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TopicProgressRepository extends JpaRepository<TopicProgress, Long> {
    Optional<TopicProgress> findByUserIdAndTopicId(Long userId, Long topicId);
}
