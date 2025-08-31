package ir.maktabsharif;

import ir.maktabsharif.model.Student;
import ir.maktabsharif.model.Teacher;
import ir.maktabsharif.repository.StudentRepository;
import ir.maktabsharif.repository.TeacherRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("postgresql-pu");
        EntityManager em = emf.createEntityManager();

        StudentRepository studentRepository = new StudentRepository(em);
        TeacherRepository teacherRepository = new TeacherRepository(em);

        // Students
        studentRepository.persist(new Student("usernameOne", "passwordOne", "studentCodeOne"));
        studentRepository.persist(new Student("usernameTwo", "passwordTwo", "studentCodeTwo"));
        studentRepository.persist(new Student("usernameThree", "passwordThree", "studentCodeThree"));
        studentRepository.persist(new Student("usernameFour", "passwordFour", "studentCodeFour"));

        // Teachers
        teacherRepository.persist(new Teacher("personalCodeOne", "teacherOne", "passwordOne"));
        teacherRepository.persist(new Teacher("personalCodeTwo", "teacherTwo", "passwordTwo"));

        // Fetch & print students
        List<Student> students = studentRepository.fetchAll();
        for (Student student : students) {
            System.out.println(student);
        }

        // Fetch only username & password
        List<Student> studentsB = studentRepository.getUsernamesAndPassword();
        for (Student student : studentsB) {
            System.out.println(student);
        }

        // Fetch with constructor
        List<Student> studentsC = studentRepository.getUsernamesAndPasswordWithContractor();
        for (Student student : studentsC) {
            System.out.println(student);
        }

        // Search
        System.out.println(studentRepository.searchStudent("%One%"));

        // Find by name
        Student student = studentRepository.findStudentByName("usernameOne");
        System.out.println(student);
    }
}
