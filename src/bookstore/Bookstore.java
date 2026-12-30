package bookstore;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import static java.lang.Math.abs;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.Parent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.event.ActionEvent;
import java.lang.reflect.Field; 
import java.util.Scanner;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.application.Platform;
import javafx.stage.WindowEvent;
import java.util.*;
import java.lang.*;
import java.io.*;



  
/**
 *
 * @author 16473
 */
public class Bookstore extends Application {
    
    Button login;
    Label usernameLabel;
    TextField enterUser;
    Label passwordLabel;
    PasswordField enterPass;
    Label welcome;
       
    Stage window;
    Label ownerWelcome;
    Scene ownerHome;
    Button ownerBooks;
    Button ownerCustomers;
    Button ownerLogout;
    Scene ownerBooksScreen;
    
    //LOGIN IV
    Owner owner = Owner.getOwner();
    Customer customer=null;
    User user=owner;
    Label alert;
    
  
    public Parent mainScreen(){
        
        alert.setText("");
        
        HBox welcomeMsg = new HBox(8);
        welcomeMsg.setAlignment(Pos.CENTER);
        welcomeMsg.getChildren().addAll(welcome); 
        
        HBox userInfo = new HBox(50);
        userInfo.setAlignment(Pos.CENTER);
        userInfo.getChildren().addAll(usernameLabel, enterUser);   
        
        HBox passInfo = new HBox(50);
        passInfo.setAlignment(Pos.CENTER);
        passInfo.getChildren().addAll(passwordLabel, enterPass);
        
        
        HBox loginBtn = new HBox(8);
        loginBtn.setAlignment(Pos.CENTER);
        loginBtn.getChildren().add(login);
                
        
        VBox parent = new VBox(30);
        parent.setPadding(new Insets(20,20,20,20));
        parent.setAlignment(Pos.CENTER);
        parent.getChildren().addAll(welcomeMsg, userInfo, passInfo, loginBtn, alert);
               
        return parent;              
 
    }
    
    
    public Parent ownerHomeScreen(){
        
        
        
        HBox ownerBooksBtn = new HBox(8);
        ownerBooksBtn.setAlignment(Pos.CENTER);
        ownerBooksBtn.getChildren().add(ownerBooks);
        
        HBox ownerCustomerBtn = new HBox(8);
        ownerCustomerBtn.setAlignment(Pos.CENTER);
        ownerCustomerBtn.getChildren().add(ownerCustomers);
        
        HBox ownerLogoutBtn = new HBox(8);
        ownerLogoutBtn.setAlignment(Pos.CENTER);
        ownerLogoutBtn.getChildren().add(ownerLogout);
        
       
        VBox parent = new VBox(20);
        parent.setPadding(new Insets(20,20,20,20));
        parent.setAlignment(Pos.CENTER);
        parent.getChildren().addAll(ownerBooksBtn, ownerCustomerBtn, ownerLogoutBtn);
        return parent; 
    }
    
    
    
    Scene ownerCustomerScreen;  
    TextField ownerCustomerUsername;
    TextField ownerCustomerPassword;
    Label ownerCustomerUserLbl;
    Label ownerCustomerPassLbl;
    Button ownerCustomerAdd;  
    Button ownerCustomerDelete;
    Button ownerCustomerBack;
    
      
    
    public void ownerCustomerAddClicked(){
        boolean found=false;

        Customer customer = new Customer(ownerCustomerUsername.getText(),ownerCustomerPassword.getText(), 0);


        for(Customer customers : owner.getCustomerList()){
            if(customer.getUsername().equals(customers.getUsername())){
                found = true;
            }
        }
        if(found==false && !(ownerCustomerUsername.getText().isEmpty()) && !(ownerCustomerPassword.getText().isEmpty())){
            owner.getCustomerTable().getItems().add(customer);
        }
        ownerCustomerUsername.clear();
        ownerCustomerPassword.clear();

    }   
   
     
    public void deleteSelectedCustomer(){        
        
        ObservableList<Customer> customerRemove = FXCollections.observableArrayList();     
        for(Customer customer : owner.getCustomerTable().getItems()){
            if(customer.getSelect().isSelected()){
                customerRemove.add(customer);
            }
        }
        
        (owner.getCustomerTable().getItems()).removeAll(customerRemove);
    }
    
    public Parent ownerCustomerScreen(){
                
        HBox tableSection = new HBox(20);
        tableSection.setAlignment(Pos.CENTER);
        
        //Name Column
        TableColumn<Customer, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setMinWidth(100);
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        
        //Password Column
        TableColumn<Customer, String> passwordColumn = new TableColumn<>("Password");
        passwordColumn.setMinWidth(100);
        passwordColumn.setCellValueFactory(new PropertyValueFactory<>("password"));
        
        //Points Column
        TableColumn<Customer, Integer> pointsColumn = new TableColumn<>("Points");
        pointsColumn.setMinWidth(100);
        pointsColumn.setCellValueFactory(new PropertyValueFactory<>("points"));
        
        
        //Select Column
        TableColumn<Customer, Integer> selectColumn = new TableColumn<>("Select");
        selectColumn.setMinWidth(100);
        selectColumn.setCellValueFactory(new PropertyValueFactory<>("select"));
        
        
        owner.getCustomerTable().setItems(owner.getCustomerList());
        owner.getCustomerTable().getColumns().addAll(nameColumn, passwordColumn, pointsColumn, selectColumn);
        tableSection.getChildren().addAll(owner.getCustomerTable());
        owner.getCustomerTable().setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        VBox userSection = new VBox(5);
        userSection.setAlignment(Pos. CENTER);
        userSection.getChildren().addAll(ownerCustomerUsername);
        
        VBox passSection = new VBox(5);
        passSection.setAlignment(Pos. CENTER);
        passSection.getChildren().addAll(ownerCustomerPassword);
        
        HBox addSection = new HBox(20);
        addSection.setAlignment(Pos.CENTER);
        addSection.getChildren().addAll(userSection, passSection, ownerCustomerAdd);        
   
        HBox bottomSection = new HBox(20);
        bottomSection.setAlignment(Pos.CENTER);
        bottomSection.getChildren().addAll(ownerCustomerDelete, ownerCustomerBack);

        VBox parent = new VBox(20);
        parent.setPadding(new Insets(20,20,20,20));
        parent.setAlignment(Pos.CENTER);
        parent.getChildren().addAll(tableSection, addSection, bottomSection);
        
        return parent; 
    
    }
    
    
    TextField bookName;
    TextField bookPrice;
    Label bookPriceLbl;
    Label bookNameLbl;
    Button addBook;
    Button deleteBook;
    Button backOwnerHome;

    
    public void ownerBookAddClicked(){
        boolean found = false;
        Book book = new Book(bookName.getText(), Double.parseDouble(bookPrice.getText()));
        for(Book books : owner.getBookList()){
            if(book.getName().equals(books.getName())){
                found = true;
            }
        }
        if(found==false && !(bookPrice.getText().isEmpty()) && !(bookName.getText().isEmpty())){
            owner.getBookTable().getItems().add(book);
        }
        bookName.clear();
        bookPrice.clear();
    } 
    
    public void ownerDeleteBookClicked(){
        
        ObservableList<Book> bookRemove = FXCollections.observableArrayList();
        
        for(Book book : owner.getBookTable().getItems()){
            if(book.getSelect().isSelected()){
                bookRemove.add(book);
            }
        }
        
        (owner.getBookTable().getItems()).removeAll(bookRemove);
        
    }
    
    
    public Parent ownerBookScreen(){
        
             
        HBox tableSection = new HBox(20);
        tableSection.setAlignment(Pos.CENTER);  
        
        //Name Column
        TableColumn<Book, String> bookNameColumn = new TableColumn<>("Name");
        bookNameColumn.setMinWidth(100);
        bookNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        
        
        //Price Column
        TableColumn<Book, Double> bookPriceColumn = new TableColumn<>("Price"); 
        bookPriceColumn.setMinWidth(100);
        bookPriceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        
        //Select Column
        TableColumn<Book, Integer> selectColumn = new TableColumn<>("Select");
        selectColumn.setMinWidth(100);
        selectColumn.setCellValueFactory(new PropertyValueFactory<>("select"));
        
        owner.getBookTable().setItems(owner.getBookList());
        
        owner.getBookTable().getColumns().addAll(bookNameColumn, bookPriceColumn, selectColumn);
        owner.getBookTable().setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableSection.getChildren().add(owner.getBookTable());
        
        VBox nameSection = new VBox(5);
        nameSection.setAlignment(Pos. CENTER);
        nameSection.getChildren().addAll(bookName);
        
        VBox priceSection = new VBox(5);
        priceSection.setAlignment(Pos. CENTER);
        priceSection.getChildren().addAll(bookPrice);
        
        HBox addSection = new HBox(20);
        addSection.setAlignment(Pos.CENTER);
        addSection.getChildren().addAll(nameSection, priceSection, addBook);
        
        HBox bottomSection = new HBox(20);
        bottomSection.setAlignment(Pos.CENTER);
        bottomSection.getChildren().addAll(deleteBook, backOwnerHome);
        
        
        VBox parent = new VBox(20);
        parent.setPadding(new Insets(20,20,20,20));
        parent.setAlignment(Pos.CENTER);
        parent.getChildren().addAll(tableSection, addSection, bottomSection);
        
  
        return parent;      
          
    }
    
    
    public void extractCustomerBooksFile(){
        try{
            Scanner sc = new Scanner(new File("books.txt"));
            String bname;
            double bprice;
            sc.useDelimiter("\n");
            while(sc.hasNextLine()){
                bname = sc.nextLine();
                bprice = Double.parseDouble(sc.nextLine());
                Book currentBook = new Book(bname, bprice);
                customer.getCustomerBooks().add(currentBook);
            }
        } catch(IOException e){
            System.out.println("An error occured.");
            e.printStackTrace();
        }
        customer.getCustomerBookTable().setItems(customer.getCustomerBooks()); 
        
    
    }
    
    //Customer Home
    Scene customerHome=null;
    Label welcomeUser;
    Button buy;
    Button redeembuy;
    Button customerLogout;
    
    
    //Redeem Screen
    Scene customerRedeem;
    Label redeemCost;
    Label customerPoints;
    Label customerStatus;
    Label redeemAlert = new Label();
   
    public Parent customerRedeemScreen(){
        
        double price=0;
        
        for(Book book : customer.getCustomerBookTable().getItems()){
            if(book.getSelect().isSelected()){
                price = price + book.getPrice();
            }
        }
                
        double discount= customer.getPoints()/100.0;
        
        
        if(discount>=price){
            customer.setPoints((discount-price)*100);
            price=0;
        }
        else{
            price=price-discount;
            customer.setPoints(price*10);
        }
        
        
        redeemCost = new Label();     
        redeemCost.setText("Total Cost: " + price);
        customerPoints = new Label();
        customerPoints.setText("Current points: " + customer.getPoints());
        customerStatus = new Label();
        customerStatus.setText("Status: " + customer.getStatus());
        
        HBox cost = new HBox(20);
        cost.setAlignment(Pos.CENTER);
        cost.getChildren().addAll(redeemCost);
        
        HBox points = new HBox(20);
        points.setAlignment(Pos.CENTER);
        points.getChildren().addAll(customerPoints);
        
        HBox status = new HBox(20);
        status.setAlignment(Pos.CENTER);
        status.getChildren().addAll(customerStatus);
        
        HBox logout = new HBox(20);
        logout.setAlignment(Pos.CENTER);
        logout.getChildren().addAll(customerLogout);
       
        VBox parent = new VBox(20);
        parent.setAlignment(Pos.CENTER);
        parent.getChildren().addAll(cost, points, status, logout);
        return parent;
     
    }
    
    
    //Buy Screen 
    Label totalCost;
    Label totalPoints;
    
    
    public void soldBook(){
        ObservableList<Book> deleteBooks = FXCollections.observableArrayList();
        for(Book book : customer.getCustomerBookTable().getItems()){
            if(book.getSelect().isSelected()){ 
               for(Book bk : owner.getBookTable().getItems()){
                    if(book.getName().equals(bk.getName())){
                        deleteBooks.add(bk);
                    }
                }
            }
        }
        (owner.getBookTable().getItems()).removeAll(deleteBooks);
        
    }         
   
    
    public Parent customerBuyScreen(){
       
        
        double price=0;
               
        for(Book book : customer.getCustomerBookTable().getItems()){
            if(book.getSelect().isSelected()){
                price = price + book.getPrice();                     
            }
        }
        
              
        double points = customer.getPoints() + (price*10);

        
        totalCost = new Label("Total Cost: " + price);
        totalPoints = new Label("Total Points: " + points);
        customerStatus = new Label();
             
   
        for(Customer currentCustomer: owner.getCustomerTable().getItems()){
            if((customer.getUsername() == currentCustomer.getUsername()) && (customer.getPassword() == currentCustomer.getPassword())){
                customer.setPoints(points);
            }
        }
            
        customerStatus.setText("Status: " + customer.getStatus());
       
          
        HBox priceSection = new HBox(20);
        priceSection.setAlignment(Pos.CENTER);
        priceSection.getChildren().add(totalCost);
        
        HBox statusSection = new HBox(20);
        statusSection.setAlignment(Pos.CENTER);
        statusSection.getChildren().add(totalPoints);
        
        HBox status = new HBox(20);
        status.setAlignment(Pos.CENTER);
        status.getChildren().addAll(customerStatus);
        
        HBox logoutSection = new HBox(20);
        logoutSection.setAlignment(Pos.CENTER);
        logoutSection.getChildren().add(customerLogout);
        
        VBox parent = new VBox(20);
        parent.setPadding(new Insets(20,20,20,20));
        parent.setAlignment(Pos.CENTER);
        parent.getChildren().addAll(priceSection, statusSection, status, logoutSection);
        
        return parent;                  
    }
 
    
    public Parent customerHomeScreen(){
        
        redeemAlert.setText("");
             
        welcomeUser = new Label();
        welcomeUser.setText("Welcome " + customer.getUsername() + ". You have " + customer.getPoints() + " points" + ". Your status is " + customer.getStatus() + ".");
        HBox welcome = new HBox(20);
        welcome.setAlignment(Pos.CENTER);
        welcome.getChildren().addAll(welcomeUser);
        
        HBox customerBookSection = new HBox(20);
        customerBookSection.setAlignment(Pos.CENTER);  
        
        //Name Column
        TableColumn<Book, String> bookNameColumn = new TableColumn<>("Name");
        bookNameColumn.setMinWidth(100);
        bookNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        
        //Price Column
        TableColumn<Book, Double> bookPriceColumn = new TableColumn<>("Price"); 
        bookPriceColumn.setMinWidth(100);
        bookPriceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        
        //Select Column
        TableColumn<Book, Integer> selectColumn = new TableColumn<>("Select");
        selectColumn.setMinWidth(100);
        selectColumn.setCellValueFactory(new PropertyValueFactory<>("select"));
        
          
        customer.getCustomerBookTable().setItems(customer.getCustomerBooks());
        customer.getCustomerBookTable().getColumns().addAll(bookNameColumn, bookPriceColumn, selectColumn);
        customer.getCustomerBookTable().setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        customerBookSection.getChildren().add(customer.getCustomerBookTable());
  
        HBox customerBottomSection = new HBox(20);
        customerBottomSection.getChildren().addAll(buy, redeembuy, customerLogout, redeemAlert);
        customerBottomSection.setAlignment(Pos.CENTER);  
               
        VBox parent = new VBox(20);
        parent.setPadding(new Insets(20,20,20,20));
        parent.setAlignment(Pos.CENTER);
        parent.getChildren().addAll(welcome, customerBookSection, customerBottomSection);
        
        return parent;
        
    }
    
   
    public static void main(String[] args) {        
        launch(args);
    }
    

    
    @Override
    public void start(Stage primaryStage) throws Exception{
        
        extractCustomerFile();
        extractBookFile();  
        
        
        //CUSTOMER
                
        
        buy = new Button();
        buy.setText("Buy");
        buy.setOnAction(e->{
            Scene buyScreen = new Scene(customerBuyScreen(), 400, 250);
            window.setScene(buyScreen);  
            soldBook();
        }) ;
        redeembuy = new Button();
        redeembuy.setText("Redeem & Buy");
        redeembuy.setOnAction(e -> {        
            if(customer.getPoints() > 0 ){
            Scene redeemScreen = new Scene(customerRedeemScreen(), 400, 250);
            window.setScene(redeemScreen);
            soldBook();
            }
            else{
                redeemAlert.setText("Insufficient points.");
            }
         });
        customerLogout = new Button();
        customerLogout.setText("Logout");
      
        
        
        //OWNER 
          
        window = primaryStage;
        window.setTitle("Bookstore App");
        
        welcome = new Label();
        welcome.setText("Welcome to the BookStore App");
        
        login = new Button();
        login.setText("Login");
        
        usernameLabel = new Label();
        usernameLabel.setText("Username");        
        enterUser = new TextField();
        
        
        passwordLabel = new Label();
        passwordLabel.setText("Password");        
        enterPass = new PasswordField();
        
        alert = new Label();
        
        // 2 Cases: One for owner and other for customer
        // When Owner presses Login button
       // login.setOnAction(e -> window.setScene(ownerHome));
        ownerBooks = new Button("Books");    
        ownerCustomers = new Button("Customers");    
        ownerLogout = new Button("Logout");
        ownerLogout.setOnAction(e -> {
            saveData();
            Scene scene = new Scene(mainScreen(), 400, 250); 
            primaryStage.setScene(scene);
            primaryStage.show(); 
        });
        
        customerLogout.setOnAction(e -> {
            customer.reset();
            saveData();
            customer=null;
            customerHome=null;
            Scene scene = new Scene(mainScreen(), 400, 250); 
            primaryStage.setScene(scene);
            primaryStage.show(); 
        });
       
        ownerHome = new Scene(ownerHomeScreen(), 400, 250);
       
        //When Owner presses Books button on ownerHome screen
        bookName = new TextField();
        bookPrice = new TextField();
        
        bookName.setPromptText("Name");
        bookPrice.setPromptText("Price");

    
        addBook = new Button("Add");
        addBook.setOnAction(e -> ownerBookAddClicked());
        deleteBook = new Button("Delete");
        deleteBook.setOnAction( e -> ownerDeleteBookClicked());
        backOwnerHome = new Button("Back");
        backOwnerHome.setOnAction(e -> window.setScene(ownerHome));
        ownerBooks.setOnAction(e -> window.setScene(ownerBooksScreen));
        ownerBooksScreen = new Scene(ownerBookScreen(), 500, 250);
        
           
        
        //When Owner presses Customer button on ownerHome screen
        ownerCustomerUsername = new TextField();
        ownerCustomerUsername.setPromptText("Username");
        
        ownerCustomerPassword = new TextField();
        ownerCustomerPassword.setPromptText("Password");
        
        ownerCustomerAdd = new Button("Add");
        ownerCustomerDelete = new Button("Delete");
        ownerCustomerDelete.setOnAction(e -> deleteSelectedCustomer());
        ownerCustomerBack = new Button("Back");
        ownerCustomerBack.setOnAction(e -> window.setScene(ownerHome));
        ownerCustomers.setOnAction(e -> window.setScene(ownerCustomerScreen));
        ownerCustomerAdd.setOnAction(e -> ownerCustomerAddClicked());
        ownerCustomerScreen = new Scene(ownerCustomerScreen(), 500, 250);  
        
       
        //LOGIN  
        login.setOnAction(e -> {
            if(verifyLogin(enterUser, enterPass)){
                if(user.equals(owner)){   
                    owner.getCustomerTable().refresh();
                    owner.getBookTable().refresh();
                    primaryStage.setScene(ownerHome); 
                }
                if(user.equals(customer)){                 
                    customerHome = new Scene(customerHomeScreen(), 400, 250);   
                    primaryStage.setScene(customerHome);    
                    extractCustomerBooksFile();
               
                }
            } else {
                alert.setText("Incorrect Username/Password");
            }
            enterUser.setText("");
            enterPass.setText("");
        });
        
        //Customer 
        
        Scene scene = new Scene(mainScreen(), 400, 250); 
        primaryStage.setScene(scene);
        primaryStage.show();
        
        window.setOnCloseRequest((WindowEvent we) -> {
            saveData();
        }); 
       
    }
   
    //Writes the cutomer lists and book lists in their respoective file
    //customers.txt and books.txt, new lists overwrites the old lists       
            
    public void saveData(){
        try {
            FileWriter bwr = new FileWriter(new File("books.txt"));
            for(Book b: owner.getBookTable().getItems()){
                bwr.write(b.getName() + "\n" + b.getPrice() + "\n");
            }
            bwr.close();
            
            FileWriter cwr = new FileWriter(new File("customers.txt"));
            for(Customer c: owner.getCustomerTable().getItems()){
                cwr.write(c.getUsername() + "\n" + c.getPassword() + "\n" + c.getPoints() + "\n");
            }
            cwr.close(); 
        } catch (IOException e) {
            System.out.println("An error occurred");
            e.printStackTrace();
        }
    }
    
       
    //Extracts the data from the customers.txt file
    //and adds them to the book inventory
    public void extractCustomerFile(){
        try{
            Scanner sc = new Scanner(new File("customers.txt"));
            sc.useDelimiter("\n");
            String cusername;
            String cpassword;
            double cpoints;
            while(sc.hasNextLine()){
                cusername = sc.nextLine();
                cpassword = sc.nextLine();
                cpoints = Double.parseDouble(sc.nextLine());                    
                Customer currentCustomer = new Customer(cusername, cpassword, cpoints);
                owner.getCustomerList().add(currentCustomer);
            }
        }
        catch(IOException e){
            System.out.println("An error occured.");
            e.printStackTrace();
        } 
        owner.getCustomerTable().setItems(owner.getCustomerList());
    }
    
     
    
    //Extracts the data from the books.txt file 
    //and adds them to the book inventory
    public void extractBookFile(){
        try{
            Scanner sc = new Scanner(new File("books.txt"));
            sc.useDelimiter("\n");
            String bname;
            double bprice;
            while(sc.hasNextLine()){
                bname = sc.nextLine();
                bprice = Double.parseDouble(sc.nextLine()); 
                Book currentBook = new Book(bname, bprice);
                owner.getBookList().add(currentBook);
            }
        } catch(IOException e){
            System.out.println("An error occured.");
            e.printStackTrace();
        }
        owner.getBookTable().setItems(owner.getBookList());    
    }
                
    
    public boolean verifyLogin(TextField u, TextField p){
        boolean flag = false;
        if(u.getText().equals(owner.getUsername()) && p.getText().equals(owner.getPassword())){
            user = owner;
            flag = true;
        }
        for (Customer c : owner.getCustomerList()) {
            if(u.getText().equals(c.getUsername()) && p.getText().equals(c.getPassword())){
                customer = c;
                user = customer;
                flag = true;
            }
        }    
        return flag;
    }
}
