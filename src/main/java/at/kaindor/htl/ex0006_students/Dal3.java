package at.kaindor.htl.ex0006_students;

import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Profile("Dal3")
@Transactional
public class Dal3 implements IDal {

    @Autowired
    private EntityManager em;

    @Override
    public void createTable() {
    }

    @Override
    public void insertData(List<Student> students) {
        for (Student student : students) {
            em.persist(student);
        }
        System.out.println("DONE: " + students.size() + " Schüler eingefügt (Dal3)");
    }

    @Override
    public List<Student> getAllData() {
        return em.createQuery("SELECT s FROM Student s", Student.class).getResultList();
    }
}
