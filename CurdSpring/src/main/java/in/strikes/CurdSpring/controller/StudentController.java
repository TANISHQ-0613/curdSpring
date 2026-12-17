package in.strikes.CurdSpring.controller;


import in.strikes.CurdSpring.entity.Student;
import in.strikes.CurdSpring.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //-->for to tell ioc -->uses controller-->component
@RequestMapping("/api/students") //-->Map different Request it is basically start address
public class StudentController {



    private StudentService studentService;

    public StudentController(StudentService studentService) {

        this.studentService = studentService;
    }

    //create student
    @PostMapping //-->Handle post  requests
     public ResponseEntity<Student> createStudent(@RequestBody Student student){
        System.out.println("Inside controller");
         Student createdstudent= studentService.createStudent(student);

         return  ResponseEntity
                     .status(HttpStatus.CREATED)
                     .body(createdstudent);

     }


    @GetMapping("/{id}")
     public ResponseEntity<Student> getStudent(@PathVariable Long id){
          Student stuRespo= studentService.getStudent(id);


          if(stuRespo == null){
              return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
          }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(stuRespo);
     }


         @GetMapping("/getAll")
         public ResponseEntity<List<Student>> getAllStudent() {

             List<Student> studentList = studentService.getAllStudent();

             if (studentList.isEmpty()) {
                 return ResponseEntity.notFound().build();
             }

             return ResponseEntity.ok(studentList);
         }

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,@RequestBody Student studentReq){
        Student stuRespo= studentService.updateStudent(id,studentReq);


        if(stuRespo == null){
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(stuRespo);
    }

    @DeleteMapping("/delete/{id}")
     public ResponseEntity<String>deleteStudent(@PathVariable Long id){
        boolean isDeleted=studentService.deleteStudent(id);

        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record Deleted");
    }

    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String>softDelete(@PathVariable Long id){
        boolean isDeleted=studentService.deleteSoft(id);

        if(!isDeleted) return  ResponseEntity.notFound().build();


        return  ResponseEntity.ok("Record Deleted softly");

    }
}


