package at.kaindor.htl.ex0006_students;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SchoolRestController {

    private final IDal dal;

    public SchoolRestController(IDal dal) {
        this.dal = dal;
    }

    @GetMapping("/school")
    public List<Student> getSchool() {
        return dal.getAllData();
    }

}
