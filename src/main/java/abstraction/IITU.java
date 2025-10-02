package abstraction;
import implementation.StudentType;

public class IITU extends University{

    public IITU(StudentType studentType){
        super(studentType);
    }

    @Override
    public void accept(StudentType studentType) {
        System.out.println("IITU accepted  "+ studentType.background());
    }

}
