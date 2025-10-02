package abstraction;
import implementation.StudentType;

public class KBTU extends University{

    public KBTU(StudentType studentType){
        super(studentType);
    }

    @Override
    public void accept(StudentType studentType){
        System.out.println("KBTU accepted "+studentType.background());
    }
}