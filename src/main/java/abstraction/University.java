package abstraction;

import implementation.StudentType;

public interface University {
     void accept(StudentType studentType);
     StudentType getStudentType();
}
