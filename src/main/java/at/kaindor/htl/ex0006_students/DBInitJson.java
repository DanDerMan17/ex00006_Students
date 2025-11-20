package at.kaindor.htl.ex0006_students;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
public class DBInitJson implements ApplicationRunner {

    private final Logger logger = LoggerFactory.getLogger(getClass());

    private final ObjectMapper om;

    public DBInitJson(ObjectMapper om) {
        this.om = om;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
//        Path path = Paths.get("Ex0006_Students_data.json");
//        School s = om.readValue(path.toFile(), School.class); // weil JSON mit {"Students" : [ {Student Objekt}, {Student Objekt}] beginnt
        // JSON ist in resources
        ClassPathResource resource = new ClassPathResource("Ex0006_Students_data.json");
        InputStream inputStream = resource.getInputStream();
        School s = om.readValue(inputStream, School.class);

        logger.info(" --> " + s);

    }
}
