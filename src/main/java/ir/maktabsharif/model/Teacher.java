package ir.maktabsharif.model;

import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;

@Entity
//@DiscriminatorColumn
public class Teacher extends User {
    private String personalCode;

    public Teacher(String personalCode, String username, String password) {
        super(username, password);
        this.personalCode = personalCode;
    }

    public Teacher(String personalCode) {
        this.personalCode = personalCode;
    }

    public Teacher() {}

    public String getPersonalCode() {
        return personalCode;
    }

    public void setPersonalCode(String personalCode) {
        this.personalCode = personalCode;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + getId() +
                ", username='" + username + '\'' +
                ", personalCode='" + personalCode + '\'' +
                '}';
    }
}
