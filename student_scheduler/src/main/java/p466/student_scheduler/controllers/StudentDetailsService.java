package p466.student_scheduler.controllers;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import p466.student_scheduler.data.StudentRepository;
import p466.student_scheduler.model.Student;

@Service
public class StudentDetailsService implements UserDetailsService {
    private final StudentRepository students;

    public StudentDetailsService(StudentRepository students) {
        this.students = students;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("StudentDetailsService.loadUserByUsername: " + username);
        Student s = students.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return User.builder()
                .username(s.getUsername())
                .password(s.getPassword())
                .roles("USER")
                .build();
    }
}
