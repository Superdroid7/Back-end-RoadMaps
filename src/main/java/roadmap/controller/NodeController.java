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
        if (newNode.getIdNodeType() == null) {
            newNode.setIdNodeType(1);
        }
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
    public List<Node> getNodes(@RequestParam(value = "idRoute", required = false) Integer idRoute) {
        List<Node> listNodes = new ArrayList<>();

        String sql = "SELECT * FROM Node";

        if (idRoute != null) {
            sql += " WHERE id_route = ?";
        }

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedstatement = connection.prepareStatement(sql)) {

            if (idRoute != null) {
                preparedstatement.setInt(1, idRoute);
            }

            try (ResultSet resultSet = preparedstatement.executeQuery()) {
                while (resultSet.next()) {
                    Node nodeFound = new Node();

                    // Recuerda que aquí las columnas (en verde) siguen siendo las de la BD (con guion bajo)
                    nodeFound.setIdNode(resultSet.getInt("id_node"));
                    nodeFound.setIdRoute(resultSet.getInt("id_route"));
                    nodeFound.setIdNodeType(resultSet.getInt("id_node_type"));
                    nodeFound.setTitle(resultSet.getString("title"));
                    nodeFound.setDescription(resultSet.getString("description"));
                    nodeFound.setDateCreate(resultSet.getTimestamp("date_create"));

                    listNodes.add(nodeFound);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar la lista de nodos: " + e.getMessage());
        }
        return listNodes;
    }
}
