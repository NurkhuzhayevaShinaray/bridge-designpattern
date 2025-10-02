package abstraction;
import implementation.StudentType;

public abstract class University {
     protected StudentType studentType;

     public University(StudentType studentType){
          this.studentType = studentType;
     }

     public  abstract void accept(StudentType studentType);

     public StudentType getStudentType() {
          return studentType;
     }

     public void setStudentType(StudentType studentType) {
          this.studentType = studentType;
     }
}
