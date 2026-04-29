package com.missiri.repository;

import com.missiri.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // دوال مساعدة للبحث
    Student findByUsernameAndPassword(String username, String password);
    java.util.Optional<Student> findByIdAndPhone(Long id, String phone);
}
