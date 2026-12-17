package in.strikes.CurdSpring.service;


import in.strikes.CurdSpring.entity.Student;
import in.strikes.CurdSpring.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {


    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {

        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student request){
        //store to db-->tell to repossitory

        System.out.println("Inside StudService");

        //IGNORE DELETED SEND BY CLIENT

        request.setDeleted(false); //mark new record as false or 0

         Student studentResp= studentRepository.save(request);

         return  studentResp;

    }

    public Student getStudent(Long id){
       Optional<Student> studResp = studentRepository.findByIdAndDeletedFalse(id);

       //we create fxn that spring do implemtation itself
        //we firt check is existing record is_Deleted is false or not

        //SELECT * FROM Student WHERE id=1 AND is_DELETED=FALSE WE REPLACE THIS BY FXN
       if(studResp.isPresent()){
           return studResp.get();
       }

       return null;
    }

    public List<Student> getAllStudent() {
        return studentRepository.findByDeletedFalse();
    }

    public Student updateStudent(Long id, Student studentReq) {

        Optional<Student> existingStudent =
                studentRepository.findByIdAndDeletedFalse(id);

        if (existingStudent.isEmpty()) {
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setSubject(studentReq.getSubject());

        return studentRepository.save(studentToSave);
    }

    public boolean deleteStudent(Long id){
        Boolean isStudent= studentRepository.existsById(id);
        if(!isStudent)return  false;

        //delete record
        studentRepository.deleteById(id);
        return true;
    }

    public boolean deleteSoft(Long id) {

        Optional<Student> existingStudent =
                studentRepository.findByIdAndDeletedFalse(id);

        if (existingStudent.isEmpty()) {
            return false;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setDeleted(true);

        studentRepository.save(studentToSave);

        return true;
    }

}


//1.endpoint listen(/app/students/post)

//2.bussiness logic

//3.Interact with db

//4.Response back to client
