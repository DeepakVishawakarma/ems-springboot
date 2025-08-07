package com.deepak.ems.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.deepak.ems.entity.Employee;

@Repository
public class EmployeeDao {

    @Autowired
    private SessionFactory sf;

    public void save(Employee emp) {
        Transaction tx = null;
        try (Session session = sf.openSession()) {
            tx = session.beginTransaction();
            session.persist(emp);
            tx.commit();
            System.out.println("Employee Saved: " + emp.getEmail());
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Save Employee error: " + e);
        }
    }

    public Employee login(String email, String password) {
        try (Session session = sf.openSession()) {
            return session.createQuery("FROM Employee WHERE email = :email AND password = :password", Employee.class)
                    .setParameter("email", email)
                    .setParameter("password", password)
                    .uniqueResult();
        } catch (Exception e) {
            System.out.println("Login error: " + e);
        }
        return null;
    }

    public Employee findByEmail(String email) {
        try (Session session = sf.openSession()) {
            List<Employee> list = session.createQuery("FROM Employee WHERE email = :email", Employee.class)
                    .setParameter("email", email)
                    .list();
            if (list != null && !list.isEmpty()) {
                return list.get(0);
            }
        } catch (Exception e) {
            System.out.println("Find by email error: " + e);
        }
        return null;
    }

    public List<Employee> getAll() {
        try (Session session = sf.openSession()) {
            return session.createQuery("FROM Employee", Employee.class).list();
        } catch (Exception e) {
            System.out.println("Get all error: " + e);
        }
        return null;
    }

    public Employee getById(int id) {
        try (Session session = sf.openSession()) {
            return session.get(Employee.class, id);
        } catch (Exception e) {
            System.out.println("Get by ID error: " + e);
        }
        return null;
    }

    public void update(Employee emp) {
        Transaction tx = null;
        try (Session session = sf.openSession()) {
            tx = session.beginTransaction();
            session.merge(emp);
            tx.commit();
            System.out.println("Employee Updated: " + emp.getEmail());
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Update Employee error: " + e);
        }
    }

    public boolean delete(int id) {
        Transaction tx = null;
        boolean isDeleted = false;
        try (Session session = sf.openSession()) {
            Employee emp = session.get(Employee.class, id);
            if (emp != null) {
                tx = session.beginTransaction();
                session.remove(emp);
                tx.commit();
                isDeleted = true;
                System.out.println("Employee Deleted: " + emp.getEmail());
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Delete Employee error: " + e);
            isDeleted = false;
        }
        return isDeleted;
    }
}