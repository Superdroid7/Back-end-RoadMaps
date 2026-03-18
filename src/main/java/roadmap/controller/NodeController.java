package roadmap.controller;

import org.springframework.web.bind.annotation.*;
import roadmap.config.DatabaseConnection;
import roadmap.model.Node;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/nodes")
@CrossOrigin(origins = "*")
public class NodeController {
    @PostMapping
    public Node createNode(@RequestBody Node newNode) {
        String sql = "INSERT INTO node (id_route,  id_node_type, title, description) VALUES (?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement preparedstatement = conn.prepareStatement(sql)){
            preparedstatement.setInt(1, newNode.getIdRoute());
            preparedstatement.setInt(2, newNode.getIdNodeType());
            preparedstatement.setString(3, newNode.getTitle());
            preparedstatement.setString(4, newNode.getDescription());
            preparedstatement.executeUpdate();

            int rowsAffected = preparedstatement.executeUpdate();
            if (rowsAffected > 0){
                try (ResultSet resultSet = preparedstatement.getGeneratedKeys()){
                    if(resultSet.next()){
                        newNode.setIdNode(resultSet.getInt(1));
                    }
                }
                return newNode;
            }else {
                return null;
            }

        } catch (SQLException e) {
            System.out.println("Error al crea el nodo: " + e.getMessage());
            return null;
        }
    }
    @GetMapping
    public List<Node> getAllNodes() {
        List<Node> listNodes = new ArrayList<>();

        String sql = "SELECT * FROM Node";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedstatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedstatement.executeQuery()) {

            while (resultSet.next()) {
                Node NodeFound = new Node();

                NodeFound.setIdNode(resultSet.getInt("id_Node"));
                NodeFound.setIdRoute(resultSet.getInt("id_route"));
                NodeFound.setIdNodeType(resultSet.getInt("type_node"));
                NodeFound.setTitle(resultSet.getString("title"));
                NodeFound.setDescription(resultSet.getString("description"));
                NodeFound.setDateCreate(resultSet.getTimestamp("date_create"));

                listNodes.add(NodeFound);
            }
        } catch (SQLException e) {
            System.out.println("error al cargar la lista. " + e.getMessage());
        }
        return listNodes;
    }
}
