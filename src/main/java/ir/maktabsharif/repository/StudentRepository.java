package ir.maktabsharif.repository;

import ir.maktabsharif.model.Student;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class StudentRepository {
    private EntityManager em;

    public StudentRepository(EntityManager em) {
        this.em = em;
    }

    public Student persist(Student student) {
        this.em.getTransaction().begin();
        em.persist(student);
        this.em.getTransaction().commit();
        return student;
    }

    public List<Student> fetchAll() {
        return this.em.createNamedQuery(Student.FETCH_ALL_STUDENT, Student.class).getResultList();
    }

    public List<Student> getUsernamesAndPassword() {
        Collection<Object[]> objects = this.em.createNamedQuery(Student.FETCH_USERNAME_AND_PASSWORD, Object[].class).getResultList();
        List<Student> students = new ArrayList<>();
        for (Object[] objs : objects) {
            Student student = new Student();
            student.setUsername((String) objs[0]);
            student.setPassword((String) objs[1]);
            students.add(student);
        }
        return students;
    }

    public List<Student> getUsernamesAndPasswordWithContractor() {
        return em.createNamedQuery(Student.FETCH_USERNAME_AND_PASSWORD_AND_STUDENT_CODE, Student.class).getResultList();
    }

    public List<Student> searchStudent(String pattern) {
        return em.createNamedQuery(Student.SEARCH_STUDENT, Student.class)
                .setParameter("pattern", pattern)
                .getResultList();
    }

    public Student findStudentByName(String username) {
        return this.em.createQuery("select s from Student s where s.username = :username", Student.class)
                .setParameter("username", username)
                .getSingleResult();
    }

//    public Student findStudentByName(String username) {
//        // * for sql mot for jpql
//        // return this.em.createNativeQuery("select * from student",Student.class).getSingleResult();
//        return (Student) this.em.createNativeQuery("select * from student where username = :username", Student.class).setParameter("username", username).getSingleResult();
//    }
}
