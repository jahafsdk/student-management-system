package com.example.studentserver.mapper;
import com.example.studentserver.entity.Student;
import java.util.List;

public interface StudentMapper {
    List<Student> selectAll();
    int insert(Student student);
    int deleteById(Integer id);
}