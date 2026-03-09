import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentConfig {

    @Bean
    public Student student(){
        Student s = new Student(102,"Sameer","AI",2);
        s.setCourse("Artificial Intelligence");
        s.setYear(2);
        return s;
    }
}