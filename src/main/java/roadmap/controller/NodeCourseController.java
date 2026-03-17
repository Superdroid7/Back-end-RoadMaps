package roadmap.controller;

import org.springframework.web.bind.annotation.*;
import roadmap.config.DatabaseConnection;
import roadmap.model.Node;
import roadmap.model.NodeCourse;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/nodecourses")
@CrossOrigin(origins = "*")
public class NodeCourseController {
    @PostMapping
    public boolean LinkNodeAndCourse(@RequestBody NodeCourse union) {
         String sql = "INSERT INTO node_course (id_node, id_course) VALUES (?, ?)";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement preparedstatement = conn.prepareStatement(sql)){

            preparedstatement.setInt(1, union.getIdNode());
            preparedstatement.setInt(2, union.getIdCourse());

            int rowsAffected = preparedstatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.out.println("error al unir el nodo y el curso: " + e.getMessage());
            return false;
        }
    }

    @GetMapping
    public List<NodeCourse> getAllNodeCourses() {
        List<NodeCourse> listNodeCourses = new ArrayList<>();

        String sql = "SELECT * FROM node_course";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedstatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedstatement.executeQuery()) {

            while (resultSet.next()) {
                NodeCourse NodeCourseFound = new NodeCourse();

                NodeCourseFound.setIdCourse(resultSet.getInt("id_node"));
                NodeCourseFound.setIdCourse(resultSet.getInt("id_course"));

                listNodeCourses.add(NodeCourseFound);
            }
        } catch (SQLException e) {
            System.out.println("error al cargar la lista. " + e.getMessage());
        }
        return listNodeCourses;
    }
}
