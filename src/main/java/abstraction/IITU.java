package abstraction;
import implementation.StudentType;

public class IITU implements University{
    protected StudentType studentType;

    public IITU(StudentType studentType){
        this.studentType=studentType;
    }

    @Override
    public void accept(StudentType studentType) {
        System.out.println("IITU accepted  "+ studentType.background());
    }

    @Override
    public StudentType getStudentType() {
        return studentType;
    }
}
