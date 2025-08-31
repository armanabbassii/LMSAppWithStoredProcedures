package ir.maktabsharif.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorColumn()

@NamedQuery(name = Student.FETCH_ALL_STUDENT, query = "select s from Student s")
@NamedQuery(name = Student.FETCH_USERNAME_AND_PASSWORD, query = "select s.username, s.password from Student s")
@NamedQuery(name = Student.FETCH_USERNAME_AND_PASSWORD_AND_STUDENT_CODE,
        query = "select NEW ir.maktabsharif.model.Student(s.username,s.password, s.studentCode) From Student s")

@NamedQuery(name = Student.SEARCH_STUDENT,
        query = "select s from Student s where s.username LIKE: pattern")
@NamedStoredProcedureQuery(
        name = "Student.SP",
        procedureName = "get_student_by_username",
        resultClasses = Student.class,
        parameters = {
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "studentusername", type = Student.class)
        }
)

public class Student extends User{

    //BestPractice
    public static final String FETCH_ALL_STUDENT = "student.fetchAll";
    public static final String FETCH_USERNAME_AND_PASSWORD = "Student.UsernameAndPassword";
    public static final String FETCH_USERNAME_AND_PASSWORD_AND_STUDENT_CODE= "Student.UsernameAndPasswordAndStudentCode";
    public static final String SEARCH_STUDENT= "Student.Search";

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)


    private Long id;
    private String username;
    private String password;
    private String studentCode;

    public Student(Long id, String username, String password, String studentCode) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.studentCode = studentCode;
    }
    public Student( String username, String password, String studentCode) {
        this.username = username;
        this.password = password;
        this.studentCode = studentCode;
    }

    public Student( String username, String password) {
        this.username = username;
        this.password = password;
    }
    public Student() {

    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", studentCode='" + studentCode + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }
}
