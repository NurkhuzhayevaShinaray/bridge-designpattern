package abstraction;
import implementation.StudentType;

public class AITU extends University{

    public AITU(StudentType studentType){
        super(studentType);
    }

    @Override
    public void accept(StudentType studentType) {
        System.out.println("AITU accepted "+ studentType.background());
    }

}
