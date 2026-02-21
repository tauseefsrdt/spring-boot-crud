package management.student_crud.controller;

import management.student_crud.dto.StudentDto;
import management.student_crud.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service){
        this.service=service;
    }
    //CREATE
    @PostMapping
    public StudentDto create(@RequestBody StudentDto dto){
        return  service.createStudent(dto);
    }
    //Read All

    @GetMapping
    public List<StudentDto> getAll() {
        return service.getAllStudents();
    }
    // READ By ID
    @GetMapping("/{id}")
    public StudentDto getById(@PathVariable Long id){
        return service.getStudentById(id);
    }

// UPDATE By ID
    @PutMapping("/{id}")
    public StudentDto updateById(
            @PathVariable Long id,
            @RequestBody StudentDto dto){

        return service.updateStudent(id, dto);
    }

    //Delete
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        service.deleteStudent(id);
        return "Student deleted successfully";
    }
}
