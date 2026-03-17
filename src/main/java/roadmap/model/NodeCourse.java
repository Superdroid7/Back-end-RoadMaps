package roadmap.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class NodeCourse {
    @JsonProperty("id_node")
    private int idNode;
    @JsonProperty("id_course")
    private int idCourse;

    public NodeCourse(){}

    public NodeCourse(int idNode, int idCourse) {
        this.idNode = idNode;
        this.idCourse = idCourse;
    }

    public int getIdNode() {
        return idNode;
    }
    public void setIdNode(int idNode) {
        this.idNode = idNode;
    }

    public int getIdCourse() {
        return idCourse;
    }
    public void setIdCourse(int idCourse) {
        this.idCourse = idCourse;
    }
}
