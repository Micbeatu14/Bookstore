/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bookstore;
import javafx.scene.control.CheckBox;
import java.io.*;
import java.util.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;

/**
 *
 * @author 16473
 */
public class Customer extends User {
    private String username;
    private String password;
    double points;
    private String status="Silver";
    private CheckBox select;
    private TableView<Book> customerBookTable = new TableView<Book>();
    private ObservableList<Book> books = FXCollections.observableArrayList(); 

    
    
   
    public Customer (String username, String password, double points){
        this.username = username;
        this.password = password;
        this.points = points;
        this.select= new CheckBox();
    }
       
     
    public void setUsername(String username){
        this.username=username;
    }
    
    public void setPassword(String password){
        this.password=password;
    }
    
    @Override
    public String getUsername(){
        return username;
    }
    
    @Override
    public String getPassword(){
        return password;
    }
    
    public double getPoints(){
        this.points = Math.round(this.points*100.0)/100.0;
        return points;
    }
        
    public String getStatus(){
       return status;
    }
    
    public CheckBox getSelect(){
        return select;
    }
    
    public void setSelect(CheckBox select){
        this.select = select;
    }
    
    public void setPoints(double points){
        this.points = points;
        if(points < 1000){
            this.status = "Silver";
        }else {
            this.status = "Gold";
        }
    }
    
    public TableView<Book> getCustomerBookTable(){
        return customerBookTable;
    }
    
    public ObservableList<Book> getCustomerBooks(){
        return books;
    }
    
    public void reset(){
        books.clear();
        customerBookTable.getItems().clear();
        customerBookTable.getColumns().clear();
    }
   
}