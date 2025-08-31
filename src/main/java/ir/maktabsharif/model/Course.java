package ir.maktabsharif.model;

import jakarta.persistence.Entity;

@Entity
public class Course extends BaseModel {
    private String title;

    public Course() {}

    public Course(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
