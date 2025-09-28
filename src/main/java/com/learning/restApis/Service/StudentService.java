package com.learning.restApis.Service;

import com.learning.restApis.Dto.AddStudentReqDto;
import com.learning.restApis.Dto.StudentDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentReqDto addStudentReqDto);

    void deleteStudent(Long id);

    StudentDto editStudent(Long id, AddStudentReqDto addStudentReqDto);

    StudentDto partialUpdateStudent(Long id, Map<String, Object> partialUpdate);
}
