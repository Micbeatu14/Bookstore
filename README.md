# Bookstore

A desktop bookstore app in Java and JavaFX, with separate screens for the store owner and for customers. Customers earn points when they buy books and can spend them on later purchases.

**Finished:** August 4, 2025

This was a group project for school, built by:

- Philo Maqar
- Anil Ramnarine
- Michael Salama

## Features

**Owner**
- Add and remove books
- Add and remove customer accounts, and see each customer's points

**Customer**
- Browse the books and buy one or more at a time
- Earn 10 points for every dollar spent
- Use points for a discount, where 100 points is worth $1
- Move from Silver to Gold status at 1,000 points

Books and customers are saved to text files when a user logs out or closes the app.

## Run it

You need JDK 11 or newer and the [JavaFX 17 SDK](https://openjfx.io). Run these from the project folder, replacing `path/to/javafx-sdk` with your own path:

```
javac --module-path path/to/javafx-sdk/lib --add-modules javafx.controls -d out src/bookstore/*.java
java --module-path path/to/javafx-sdk/lib --add-modules javafx.controls -cp out bookstore.Bookstore
```

Log in as the owner with `admin` / `admin`, or as the sample customer with `demo` / `demo`.

## Code

| File | What it does |
|---|---|
| `Bookstore.java` | Screens, login, purchases, and loading and saving |
| `User.java` | Abstract class shared by the owner and customers |
| `Owner.java` | The single owner account (singleton), with the book and customer lists |
| `Customer.java` | A customer's login, points and status |
| `Book.java` | A book's name and price |

## Limitations

- Passwords are stored as plain text, so don't use real ones.
- A Gold customer shows as Silver after the app restarts, until their next purchase.
