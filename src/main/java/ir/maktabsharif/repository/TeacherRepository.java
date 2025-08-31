package ir.maktabsharif.repository;

import ir.maktabsharif.model.Student;
import ir.maktabsharif.model.Teacher;
import jakarta.persistence.EntityManager;

public class TeacherRepository {
    private EntityManager em;

    public TeacherRepository(EntityManager em) {
        this.em = em;
    }

    public Teacher persis(Teacher teacher) {
        this.em.getTransaction().begin();
        em.persist(teacher);
        this.em.getTransaction().commit();
        return teacher;
    }
}