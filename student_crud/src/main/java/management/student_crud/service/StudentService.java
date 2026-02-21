package management.student_crud.service;

import management.student_crud.dto.StudentDto;
import management.student_crud.entity.Student;
import management.student_crud.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository){
        this.repository=repository;
    }
    //Create
    public StudentDto createStudent(StudentDto dto){
        Student student=new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());

        Student saved=repository.save(student);
        return new StudentDto(
                saved.getId(),
                saved.getName(),
                saved.getEmail()
        );
    }
    //Read All
    public List<StudentDto> getAllStudents(){
        return repository.findAll()
                .stream()
                .map(student -> new StudentDto(
                        student.getId(),
                        student.getName(),
                        student.getEmail()
                ))
                .collect(Collectors.toList());
    }
    //Read By ID
    public StudentDto getStudentById(Long id){
        Student student=repository.findById(id).orElse(null);
        if(student == null) return  null;
        return new StudentDto(
                student.getId(),
                student.getName(),
                student.getEmail()
        );
    }

    //Update by ID
    public StudentDto updateStudent(Long id, StudentDto dto){

        Student student = repository.findById(id).orElse(null);

        if(student == null){
            return null;
        }

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());

        Student updatedStudent = repository.save(student);
        return new StudentDto(
                updatedStudent.getId(),
                updatedStudent.getName(),
                updatedStudent.getEmail()
        );
    }


    //Delete By Id
    public void deleteStudent(Long id){
        repository.deleteById(id);
    }
}
