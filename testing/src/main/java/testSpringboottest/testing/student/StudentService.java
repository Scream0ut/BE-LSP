package testSpringboottest.testing.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    public void addNewStudent(Student student) {
        Optional<Student> studentOptional = studentRepository.findStudentByEmail(student.getEmail());

        if (studentOptional.isPresent()) {
            throw new IllegalStateException("Student with email " + student.getEmail() + " already exists");
        }
        studentRepository.save(student);
    }

    public void deleteStudent(long id) {
       boolean exist =  studentRepository.existsById(id);
       if (!exist) {
            throw new IllegalStateException("Student with id " + id + " does not exist");
       }
       studentRepository.deleteById(id);
    }

    @Transactional
    public void updateStudent(long id, Student newStudent) {
        Optional<Student> studentId = studentRepository.findById(id);
       if (studentId.isPresent()){
            Student existingStudent = studentId.get();

            if(newStudent.getEmail() != null && !newStudent.getEmail().isEmpty()){
                Optional<Student> userWithSameEmail = studentRepository.findStudentByEmail(newStudent.getEmail());
                if(userWithSameEmail.isPresent() && !userWithSameEmail.get().getId().equals(id)){
                    throw new IllegalStateException("Email '" + newStudent.getEmail() +"' is already in use.");
                }
                existingStudent.setEmail(newStudent.getEmail());
            }

            if(newStudent.getEmail() != null && !newStudent.getName().isEmpty()){
                existingStudent.setName(newStudent.getName());
            }

            studentRepository.save(existingStudent);
        }else {
            throw new IllegalStateException("User not Found with id: " +id);
       }
    }
}
