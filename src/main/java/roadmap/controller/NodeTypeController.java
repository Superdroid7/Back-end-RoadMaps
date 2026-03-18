package roadmap.controller;

import org.springframework.web.bind.annotation.*;
import roadmap.config.DatabaseConnection;
import java.sql.*;
import java.util.*;

@RestController
@RequestMapping("/api/node-types")
@CrossOrigin(origins = "*")
public class NodeTypeController {

    @GetMapping
    public List<Map<String, Object>> getAllNodeTypes() {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT * FROM node_type";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> type = new HashMap<>();
                type.put("id_node_type", rs.getInt("id_node_type"));
                type.put("name", rs.getString("name"));
                list.add(type);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }
}