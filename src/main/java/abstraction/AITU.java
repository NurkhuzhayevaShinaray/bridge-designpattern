package abstraction;
import implementation.StudentType;

public class AITU implements University{
    protected StudentType studentType;

    public AITU(StudentType studentType){
        this.studentType=studentType;
    }

    @Override
    public void accept(StudentType studentType) {
        System.out.println("AITU accepted "+ studentType.background());
    }

    @Override
    public StudentType getStudentType() {
        return studentType;
    }
}
