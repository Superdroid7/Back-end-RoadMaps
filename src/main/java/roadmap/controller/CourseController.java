package roadmap.controller;

import org.springframework.web.bind.annotation.*;
import roadmap.config.DatabaseConnection;
import roadmap.model.Course;
import roadmap.model.Course;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*")
public class CourseController {
    @PostMapping
    public Course createCourse(@RequestBody Course newCourse){
        String sql = "INSERT INTO course (title, description) VALUES (?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement preparedstatement = conn.prepareStatement(sql)){

            preparedstatement.setString(1, newCourse.getTitle());
            preparedstatement.setString(2, newCourse.getDescription());

            int rowsAffected = preparedstatement.executeUpdate();
            if (rowsAffected > 0){
                try (ResultSet resultSet = preparedstatement.getGeneratedKeys()){
                    if(resultSet.next()){
                        newCourse.setIdCourse(resultSet.getInt(1));
                    }
                }
                return newCourse;
            }else {
                return null;
            }

        } catch (SQLException e) {
            System.out.println("Error al crea el curso: " + e.getMessage());
            return null;
        }
    }
    
    @GetMapping
    public List<Course> getAllCourses() {
        List<Course> listCourses = new ArrayList<>();

        String sql = "SELECT * FROM Course";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedstatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedstatement.executeQuery()) {

            while (resultSet.next()) {
                Course CourseFound = new Course();

                CourseFound.setIdCourse(resultSet.getInt("id_Course"));
                CourseFound.setTitle(resultSet.getString("title"));
                CourseFound.setDescription(resultSet.getString("description"));
                CourseFound.setDateCreate(resultSet.getTimestamp("date_create"));

                listCourses.add(CourseFound);
            }
        } catch (SQLException e) {
            System.out.println("error al cargar la lista. " + e.getMessage());
        }
        return listCourses;
    }
}
