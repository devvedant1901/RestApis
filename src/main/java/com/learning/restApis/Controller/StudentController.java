package com.learning.restApis.Controller;

import com.learning.restApis.Dto.AddStudentReqDto;
import com.learning.restApis.Dto.StudentDto;
import com.learning.restApis.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("students")
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudents(){
//        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id){
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDto> createStudent(@RequestBody @Valid AddStudentReqDto addStudentReqDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentReqDto));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return  ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> editStudent(@PathVariable Long id , @RequestBody AddStudentReqDto addStudentReqDto){

        return ResponseEntity.ok(studentService.editStudent(id,addStudentReqDto));
    }


    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> partialUpdate(@PathVariable Long id ,@RequestBody Map<String,Object> partialUpdate){
        System.out.println("inside patch");
        return ResponseEntity.ok(studentService.partialUpdateStudent(id,partialUpdate));
    }

}
