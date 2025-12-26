package com.Student.Studentmanagement.Repository;

import com.Student.Studentmanagement.EntityClass.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>
{
    Student save(Student s);

    Optional<Student> findById(Long id);

    List<Student> findAll();

    void deleteById(Long id);
}
