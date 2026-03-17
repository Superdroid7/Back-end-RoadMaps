package roadmap.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.sql.Timestamp;

public class Node {
    @JsonProperty("id_node")
    private int idNode;
    @JsonProperty("id_route")
    private int idRoute;
    @JsonProperty("id_node_type")
    private int idNodeType;
    private String title;
    private String description;
    private String typenode;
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

    public String getTypenode() {
        return typenode;
    }
    public void setTypenode(String typenode) {
        this.typenode = typenode;
    }

    public Timestamp getDateCreate() {
        return dateCreate;
    }
    public void setDateCreate(Timestamp dateCreate) {
        this.dateCreate = dateCreate;
    }
}
