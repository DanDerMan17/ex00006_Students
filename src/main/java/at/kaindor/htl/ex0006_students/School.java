package at.kaindor.htl.ex0006_students;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

@Data
public class School {
    @JsonProperty("STUDENTS")
    private List<Student> students = new ArrayList<>();
}
