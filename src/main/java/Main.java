import abstraction.*;
import implementation.*;

public class Main {
    public static void main(String[] args) {
        University aituNIS = new AITU(new NISstudent());
        aituNIS.accept(aituNIS.getStudentType());

        University kbtuPublic = new KBTU(new PublicSchoolStudent());
        kbtuPublic.accept(kbtuPublic.getStudentType());

        University aituPublic = new AITU(new PublicSchoolStudent());
        aituPublic.accept(aituPublic.getStudentType());
    }
}