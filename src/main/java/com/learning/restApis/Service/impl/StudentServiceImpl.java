package com.learning.restApis.Service.impl;

import com.learning.restApis.Dto.AddStudentReqDto;
import com.learning.restApis.Dto.StudentDto;
import com.learning.restApis.Entity.Student;
import com.learning.restApis.Repository.StudentRepository;
import com.learning.restApis.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepo;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> student= studentRepo.findAll();

        return student
                .stream()
                .map(s -> new StudentDto(s.getId(),s.getName(),s.getEmail())).toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {
        //Optional<Student> s = studentRepo.findById(id);

        Student std = studentRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));

        return modelMapper.map(std,StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentReqDto addStudentReqDto) {
        Student  newStudent= modelMapper.map(addStudentReqDto,Student.class);
        Student student= studentRepo.save(newStudent);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void deleteStudent(Long id) {
        if(!studentRepo.existsById(id))
            throw new IllegalArgumentException("Student not found with id: " + id);

        studentRepo.deleteById(id);
    }

    @Override
    public StudentDto editStudent(Long id, AddStudentReqDto addStudentReqDto) {
        Student student = studentRepo.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Student not found with id: " + id));
        modelMapper.map(addStudentReqDto,student);
        student = studentRepo.save(student);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto partialUpdateStudent(Long id, Map<String, Object> partialUpdate) {
        Student student = studentRepo.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Student not found with id: " + id));

        partialUpdate.forEach((field, value) -> {
            switch (field) {
                case "name":
                    if (value instanceof String) {
                        student.setName((String) value);
                    } else {
                        throw new IllegalArgumentException("Invalid type for name");
                    }
                    break;

                case "email":
                    if (value instanceof String) {
                        student.setEmail((String) value);
                    } else {
                        throw new IllegalArgumentException("Invalid type for email");
                    }
                    break;

                default:
                    throw new IllegalArgumentException("Field is not supported: " + field);
            }
        });

        Student savedStudent = studentRepo.save(student);
        return modelMapper.map(savedStudent,StudentDto.class);
    }
}
