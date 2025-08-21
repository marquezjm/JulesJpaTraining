package com.example.courseplatform.service;

import com.example.courseplatform.model.Topic;
import com.example.courseplatform.model.TopicProgress;
import com.example.courseplatform.model.User;
import com.example.courseplatform.repository.TopicProgressRepository;
import com.example.courseplatform.repository.TopicRepository;
import com.example.courseplatform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ProgressService {

    @Autowired
    private TopicProgressRepository topicProgressRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TopicRepository topicRepository;

    @Transactional
    public void markTopicAsCompleted(Long userId, Long topicId) {
        // Check if progress already exists
        Optional<TopicProgress> existingProgress = topicProgressRepository.findByUserIdAndTopicId(userId, topicId);

        if (existingProgress.isEmpty()) {
            User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
            Topic topic = topicRepository.findById(topicId).orElseThrow(() -> new RuntimeException("Topic not found"));

            TopicProgress newProgress = new TopicProgress(user, topic);
            newProgress.setCompletedAt(LocalDateTime.now());
            topicProgressRepository.save(newProgress);
        }
    }
}
