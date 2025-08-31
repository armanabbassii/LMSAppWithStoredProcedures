package ir.maktabsharif;

import ir.maktabsharif.model.Student;
import ir.maktabsharif.model.Teacher;
import ir.maktabsharif.repository.StudentRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("postgresql-pu");
        EntityManager em = emf.createEntityManager();

        StudentRepository studentRepository = new StudentRepository(em);

        StudentRepository studentRepository1 = new StudentRepository(em);

        studentRepository.persist(new Student("usernameOne", "passwordOne", "studentCodeOne"));
        studentRepository.persist(new Student("usernameTwo", "passwordTwo", "studentCodeTwo"));
        studentRepository.persist(new Student("usernameThree", "passwordThree", "studentCodeThree"));
        studentRepository.persist(new Student("usernameFour", "passwordFour", "studentCodeFour"));


        em.persist(new Teacher("personalCodeOne"));
        em.persist(new Teacher("personalCodeTwo"));
        List<Student> students = studentRepository.fetchAll();
        for(Student student : students){
            System.out.println(student);
        }

        List<Student> studentsB = studentRepository.getUsernamesAndPassword();
        for(Student student : studentsB){
            System.out.println(student);
        }

        List<Student> studentsC = studentRepository.getUsernamesAndPasswordWithContractor();
        for(Student student : studentsC){
            System.out.println(student);
        }

        System.out.println(studentRepository.searchStudent("%One%"));

        Student student = studentRepository.findStudentByName("usernameOne");
        System.out.println(student);
    }
}
