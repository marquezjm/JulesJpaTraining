package com.example.courseplatform.controller;

import com.example.courseplatform.model.Course;
import com.example.courseplatform.model.Topic;
import com.example.courseplatform.model.User;
import com.example.courseplatform.model.TopicProgress;
import com.example.courseplatform.repository.TopicRepository;
import com.example.courseplatform.repository.UserRepository;
import com.example.courseplatform.service.CourseService;
import com.example.courseplatform.service.EnrollmentService;
import com.example.courseplatform.service.ProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private ProgressService progressService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TopicRepository topicRepository;

    @PostMapping("/{courseId}/enroll")
    public String enrollInCourse(@PathVariable Long courseId, @AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        enrollmentService.enrollUserInCourse(user.getId(), courseId);
        return "redirect:/";
    }

    @GetMapping("/{id}")
    public String courseDetail(@PathVariable Long id, Model model, @AuthenticationPrincipal UserDetails userDetails) {
        Course course = courseService.findCourseWithDetails(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        User user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Set<Long> completedTopicIds = user.getTopicProgresses().stream()
                .filter(TopicProgress::isCompleted)
                .map(tp -> tp.getTopic().getId())
                .collect(Collectors.toSet());

        model.addAttribute("course", course);
        model.addAttribute("completedTopicIds", completedTopicIds);
        return "course-detail";
    }

    @PostMapping("/topics/{topicId}/complete")
    public String completeTopic(@PathVariable Long topicId, @AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        progressService.markTopicAsCompleted(user.getId(), topicId);

        Topic topic = topicRepository.findById(topicId).orElseThrow(() -> new RuntimeException("Topic not found"));
        return "redirect:/courses/" + topic.getModule().getCourse().getId();
    }
}
