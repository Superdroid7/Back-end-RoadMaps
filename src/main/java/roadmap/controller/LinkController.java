package roadmap.controller;

import org.springframework.web.bind.annotation.*;
import roadmap.config.DatabaseConnection;
import roadmap.model.Course;
import roadmap.model.Link;
import roadmap.model.Link;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/links")
@CrossOrigin(origins = "*")
public class LinkController {
    @PostMapping
    public Link createLink(@RequestBody Link newLink){
        String sql = "INSERT INTO link (title, url) VALUES (?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement preparedstatement = conn.prepareStatement(sql)){

            preparedstatement.setString(1, newLink.getTitle());
            preparedstatement.setString(2, newLink.getUrl());

            int rowsAffected = preparedstatement.executeUpdate();
            if (rowsAffected > 0){
                try (ResultSet resultSet = preparedstatement.getGeneratedKeys()){
                    if(resultSet.next()){
                        newLink.setIdLink(resultSet.getInt(1));
                    }
                }
                return newLink;
            }else {
                return null;
            }

        } catch (SQLException e) {
            System.out.println("Error al crea el link: " + e.getMessage());
            return null;
        }
    }

    @GetMapping
    public List<Link> getAllLinks() {
        List<Link> listLinks = new ArrayList<>();

        String sql = "SELECT * FROM Link";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedstatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedstatement.executeQuery()) {

            while (resultSet.next()) {
                Link LinkFound = new Link();

                LinkFound.setIdLink(resultSet.getInt("id_Link"));
                LinkFound.setTitle(resultSet.getString("title"));
                LinkFound.setUrl(resultSet.getString("url"));
                LinkFound.setDateCreate(resultSet.getTimestamp("date_create"));

                listLinks.add(LinkFound);
            }
        } catch (SQLException e) {
            System.out.println("error al cargar la lista. " + e.getMessage());
        }
        return listLinks;
    }
}
