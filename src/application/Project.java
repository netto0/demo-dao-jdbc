package application;

import java.util.Date;

import model.entities.Department;
import model.entities.Seller;

public class Project {
    public static void main(String[] args) {
        Department obj1 = new Department(1, "teste");
        Seller seller = new Seller(1, "bob", "bob@gmail.com", new Date(), 3000.00, obj1);
        System.out.println(seller);
    }
}
