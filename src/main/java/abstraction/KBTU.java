package abstraction;
import implementation.StudentType;

public class KBTU implements University{
    protected StudentType studentType;

    public KBTU(StudentType studentType){
        this.studentType=studentType;
    }

    @Override
    public void accept(StudentType studentType){
        System.out.println("KBTU accepted "+studentType.background());
    }

    @Override
    public StudentType getStudentType() {
        return studentType;
    }
}