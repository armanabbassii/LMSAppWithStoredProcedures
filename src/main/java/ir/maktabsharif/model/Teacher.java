package ir.maktabsharif.model;

import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

@Entity
@DiscriminatorColumn
public class Teacher extends BaseModel{
    private String personalCode;

    public Teacher(String personalCode) {
        this.personalCode = personalCode;
    }

    public Teacher() {
    }

    public Teacher(String personalCode, String username, String password){
        this.personalCode = personalCode;
    }
}
