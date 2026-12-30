/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bookstore;
import java.io.*;
import java.util.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;

public class Owner extends User {
    //Instance Variables
    private static Owner instance; //single owner instance
    private String username; //username
    private String password; //password
    
    private TableView<Customer> ownerCustomerTable = new TableView<>(); 
    private ObservableList<Customer> customers = FXCollections.observableArrayList(); 
    
    private TableView<Book> ownerBookTable = new TableView<>();
    private ObservableList<Book> books = FXCollections.observableArrayList(); 
    
  
 
    
    //Private Owner Constructor
    private Owner(){
        username = "admin";
        password = "admin";
    }
    
    //Access to owner instance
    public static Owner getOwner(){
        if(instance == null){
            instance = new Owner();
        }
        return instance;
    }
    
    //returns username when called
    @Override
    public String getUsername(){
        return username;
    }
    
    @Override    
    //returns password when called
    public String getPassword(){
        return password;
    }
    
    //adds book to the book inventory
    public void addBook(Book b){
        books.add(b);
    }
        
    //removes book to the book inventory
    public void removeBook(Book b){
        books.remove(b);  
    }
    
    //adds customer to the customer inventory
    public void addCustomer(Customer c){
        customers.add(c);
    }
    
    //removes customer to the customer inventory
    public void removeCustomer(Customer c){
        customers.remove(c);
    }
    
    //Access to book inventory. Returns List of books
    public ObservableList<Book> getBookList(){
        return books;
    }
    
    //Access to customer inventory. Returns List of customers
    public ObservableList<Customer> getCustomerList(){
        return customers;
    }
    
    public TableView<Customer> getCustomerTable(){
        return ownerCustomerTable;
    }
    
    public TableView<Book> getBookTable(){
        return ownerBookTable;
    }
       
}