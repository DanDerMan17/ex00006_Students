package at.kaindor.htl.ex0006_students;

import java.util.List;

public interface IDal {

    void createTable();
    void insertData(List<Student> students);
    List<Student> getAllData();

}
