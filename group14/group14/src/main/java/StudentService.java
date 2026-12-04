import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepo repo;

     public List<Student> viewStudents(){
        return repo.findAll();
    }

    public Student updateStudent(Integer id, Student student) {
    }
    public Student saveStudent(Student student){
    }
    public Student deleteStudent(Integer id){
    }
}
