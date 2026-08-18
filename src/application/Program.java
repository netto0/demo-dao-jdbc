package application;

import java.util.Date;
import java.util.List;

import db.DbException;
import model.dao.DaoFactory;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

public class Program {
    public static void main(String[] args) {

        SellerDao sellerDao = DaoFactory.createSellerDao();
        System.out.println("=== Test #1: seller findById ===");
        System.out.println(sellerDao.findById(3));
        System.out.println("=== Test #2: seller findByDepartment ===");
        Department department = new Department(2, "Electronics");
        List<Seller> filteredSellers = sellerDao.findByDepartment(department);
        for (Seller seller : filteredSellers) {
            System.out.println(seller);
        }
        System.out.println("=== Test #3: seller findAll ===");
        List<Seller> sellers = sellerDao.findAll();
        for (Seller seller : sellers) {
            System.out.println(seller);
        }

        // System.out.println("=== Test #4: Insert seller ===");
        // Seller chulapa = new Seller();
        // chulapa.setName("Renato Gaucho");
        // chulapa.setEmail("rgaucho@gmail.com");
        // chulapa.setBirthDate(new Date());
        // chulapa.setBaseSalary(5400.99);
        // chulapa.setDepartment(department);

        // try {
        // sellerDao.insert(chulapa);
        // System.out.println("Inserted! Seller id = " + chulapa.getId());
        // } catch (Exception e) {
        // throw new DbException(e.getMessage());
        // }

        System.out.println("=== Test #5: Update seller ===");
        Seller sellerToUpdate = new Seller(10, "Ronaldo Fenomeno", "ronaldinho9@gmail.com", new Date(), 600000.00,
                new Department(4, "Books"));

        try {
            sellerDao.update(sellerToUpdate);
        } catch (Exception e) {
            throw new DbException(e.getMessage());
        }

    }
}