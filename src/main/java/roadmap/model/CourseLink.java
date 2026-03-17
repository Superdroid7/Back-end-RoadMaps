package roadmap.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CourseLink {
    @JsonProperty("id_course")
    private int idCourse;
    @JsonProperty("id_link")
    private int idLink;

    public CourseLink() {
    }

    public int getIdCourse() {
        return idCourse;
    }
    public void setIdCourse(int idCourse) {
        this.idCourse = idCourse;
    }

    public int getIdLink() {
        return idLink;
    }
    public void setIdLink(int idLink) {
        this.idLink = idLink;
    }
}
