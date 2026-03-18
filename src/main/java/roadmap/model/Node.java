package roadmap.model;

import java.sql.Timestamp;

public class Node {
    private int idNode;
    private int idRoute;
    private int idNodeType;
    private String title;
    private String description;
    private Timestamp dateCreate;

    public Node(){}

    public int getIdNode() {
        return idNode;
    }
    public void setIdNode(int idNode) {
        this.idNode = idNode;
    }

    public int getIdRoute() {
        return idRoute;
    }
    public void setIdRoute(int idRoute) {
        this.idRoute = idRoute;
    }

    public int getIdNodeType() {
        return idNodeType;
    }
    public void setIdNodeType(int idNodeType) {
        this.idNodeType = idNodeType;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public Timestamp getDateCreate() {
        return dateCreate;
    }
    public void setDateCreate(Timestamp dateCreate) {
        this.dateCreate = dateCreate;
    }
}
