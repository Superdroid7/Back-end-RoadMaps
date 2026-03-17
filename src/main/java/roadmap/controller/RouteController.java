package roadmap.controller;

import org.springframework.web.bind.annotation.*;
import roadmap.config.DatabaseConnection;
import roadmap.model.Route;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/routes")
@CrossOrigin(origins = "*")
public class RouteController {

    @PostMapping
    public Route createRoute(@RequestBody Route newRoute){
        String sql = "INSERT INTO route (name, description) VALUES (?,?)";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement preparedstatement = conn.prepareStatement(sql)){

            preparedstatement.setString(1, newRoute.getName());
            preparedstatement.setString(2, newRoute.getDescription());

            int rowsAffected = preparedstatement.executeUpdate();
            if (rowsAffected > 0){
                try (ResultSet resultSet = preparedstatement.getGeneratedKeys()){
                    if(resultSet.next()){
                        newRoute.setIdRoute(resultSet.getInt(1));
                    }
                }
                return newRoute;
            }else {
                return null;
            }

        } catch (SQLException e) {
            System.out.println("error al crear la ruta: " + e.getMessage());
            return null;
        }

    }
    @GetMapping
    public List<Route> getAllRoutes(){
        List<Route> listRoutes = new ArrayList<>();
        
        String sql = "SELECT * FROM route";

        try(Connection connection = DatabaseConnection.getConnection();
            PreparedStatement preparedstatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedstatement.executeQuery()) {
            
            while (resultSet.next()){
                Route routeFound = new Route();
                
                routeFound.setIdRoute(resultSet.getInt("id_route"));
                routeFound.setName(resultSet.getString("name"));
                routeFound.setDescription(resultSet.getString("description"));
                routeFound.setDateCreate(resultSet.getTimestamp("date_create"));
                
                listRoutes.add(routeFound);
            }
        } catch (SQLException e){
            System.out.println("error al cargar la lista. " + e.getMessage());;
        }
        return listRoutes;
    }
}
