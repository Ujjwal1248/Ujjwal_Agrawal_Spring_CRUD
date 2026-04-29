package CRUD_Ujjwal.demo;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Student {
    @JsonProperty("id")
    private Integer id_UJJWAL_AGRAWAL_111;
    @JsonProperty("name")
    private String name_UJJWAL_AGRAWAL_111;
    @JsonProperty("email")
    private String email_UJJWAL_AGRAWAL_111;
    @JsonProperty("course")
    private String course_UJJWAL_AGRAWAL_111;

    public Student() {
    }

    public Student(Integer id_UJJWAL_AGRAWAL_111, String name_UJJWAL_AGRAWAL_111, String email_UJJWAL_AGRAWAL_111, String course_UJJWAL_AGRAWAL_111) {
        this.id_UJJWAL_AGRAWAL_111 = id_UJJWAL_AGRAWAL_111;
        this.name_UJJWAL_AGRAWAL_111 = name_UJJWAL_AGRAWAL_111;
        this.email_UJJWAL_AGRAWAL_111 = email_UJJWAL_AGRAWAL_111;
        this.course_UJJWAL_AGRAWAL_111 = course_UJJWAL_AGRAWAL_111;
    }

    public Integer getId() {
        return id_UJJWAL_AGRAWAL_111;
    }

    public void setId(Integer id_UJJWAL_AGRAWAL_111) {
        this.id_UJJWAL_AGRAWAL_111 = id_UJJWAL_AGRAWAL_111;
    }

    public String getName() {
        return name_UJJWAL_AGRAWAL_111;
    }

    public void setName(String name_UJJWAL_AGRAWAL_111) {
        this.name_UJJWAL_AGRAWAL_111 = name_UJJWAL_AGRAWAL_111;
    }

    public String getEmail() {
        return email_UJJWAL_AGRAWAL_111;
    }

    public void setEmail(String email_UJJWAL_AGRAWAL_111) {
        this.email_UJJWAL_AGRAWAL_111 = email_UJJWAL_AGRAWAL_111;
    }

    public String getCourse() {
        return course_UJJWAL_AGRAWAL_111;
    }

    public void setCourse(String course_UJJWAL_AGRAWAL_111) {
        this.course_UJJWAL_AGRAWAL_111 = course_UJJWAL_AGRAWAL_111;
    }
}
