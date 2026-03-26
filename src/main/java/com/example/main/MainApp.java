package com.example.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.example.entity.Product;
import com.example.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // ==============================
        // 1. Sorting by Price (Ascending)
        // ==============================
        System.out.println("---- Price ASC ----");
        List<Product> list1 = session.createQuery(
                "FROM Product ORDER BY price ASC", Product.class).list();

        for (Product p : list1) {
            System.out.println(p.getName() + " " + p.getPrice());
        }

        // ==============================
        // 2. Sorting by Price (Descending)
        // ==============================
        System.out.println("---- Price DESC ----");
        List<Product> list2 = session.createQuery(
                "FROM Product ORDER BY price DESC", Product.class).list();

        for (Product p : list2) {
            System.out.println(p.getName() + " " + p.getPrice());
        }

        // ==============================
        // 3. Sort by Quantity (Highest First)
        // ==============================
        System.out.println("---- Quantity DESC ----");
        List<Product> list3 = session.createQuery(
                "FROM Product ORDER BY quantity DESC", Product.class).list();

        for (Product p : list3) {
            System.out.println(p.getName() + " " + p.getQuantity());
        }

        // ==============================
        // 4. Pagination (First 3)
        // ==============================
        System.out.println("---- First 3 Products ----");
        Query<Product> query1 = session.createQuery("FROM Product", Product.class);
        query1.setFirstResult(0);
        query1.setMaxResults(3);

        List<Product> page1 = query1.list();
        for (Product p : page1) {
            System.out.println(p.getName());
        }

        // ==============================
        // 5. Pagination (Next 3)
        // ==============================
        System.out.println("---- Next 3 Products ----");
        Query<Product> query2 = session.createQuery("FROM Product", Product.class);
        query2.setFirstResult(3);
        query2.setMaxResults(3);

        List<Product> page2 = query2.list();
        for (Product p : page2) {
            System.out.println(p.getName());
        }

        // ==============================
        // 6. Aggregate - Total Count
        // ==============================
        Long total = session.createQuery(
                "SELECT COUNT(*) FROM Product", Long.class).uniqueResult();
        System.out.println("Total Products: " + total);

        // ==============================
        // 7. Count where quantity > 0
        // ==============================
        Long available = session.createQuery(
                "SELECT COUNT(*) FROM Product WHERE quantity > 0", Long.class).uniqueResult();
        System.out.println("Available Products: " + available);

        // ==============================
        // 8. Group By Description
        // ==============================
        System.out.println("---- Group By Description ----");
        List<Object[]> groupList = session.createQuery(
                "SELECT description, COUNT(*) FROM Product GROUP BY description").list();

        for (Object[] row : groupList) {
            System.out.println(row[0] + " : " + row[1]);
        }

        // ==============================
        // 9. Min & Max Price (FIXED)
        // ==============================
        Object[] minMax = (Object[]) session.createQuery(
                "SELECT MIN(price), MAX(price) FROM Product").uniqueResult();

        System.out.println("Min Price: " + minMax[0]);
        System.out.println("Max Price: " + minMax[1]);

        // ==============================
        // 10. WHERE (Price Range)
        // ==============================
        System.out.println("---- Price between 1000 and 30000 ----");
        List<Product> rangeList = session.createQuery(
                "FROM Product WHERE price BETWEEN 1000 AND 30000", Product.class).list();

        for (Product p : rangeList) {
            System.out.println(p.getName() + " " + p.getPrice());
        }

        // ==============================
        // 11. LIKE Queries
        // ==============================

        // Starts with 'L'
        System.out.println("---- Starts with L ----");
        List<Product> like1 = session.createQuery(
                "FROM Product WHERE name LIKE 'L%'", Product.class).list();

        for (Product p : like1) {
            System.out.println(p.getName());
        }

        // Ends with 'e'
        System.out.println("---- Ends with e ----");
        List<Product> like2 = session.createQuery(
                "FROM Product WHERE name LIKE '%e'", Product.class).list();

        for (Product p : like2) {
            System.out.println(p.getName());
        }

        // Contains 'ap'
        System.out.println("---- Contains 'ap' ----");
        List<Product> like3 = session.createQuery(
                "FROM Product WHERE name LIKE '%ap%'", Product.class).list();

        for (Product p : like3) {
            System.out.println(p.getName());
        }

        // Exact length = 5
        System.out.println("---- Name length = 5 ----");
        List<Product> like4 = session.createQuery(
                "FROM Product WHERE LENGTH(name) = 5", Product.class).list();

        for (Product p : like4) {
            System.out.println(p.getName());
        }

        session.close();
    }
}