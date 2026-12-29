# Store Inventory Management System

>**Course project:** This application was built as part of the *Web Application Development* course. It is a prototype for learning purposes and is not intended for commercial use or production deployment.

## About the Project

A web application for managing store items and their quantities, built with Spring Boot. Users can keep track of the inventory, and admins can also manage user accounts.

## Features

- Add, view, update and delete items (name, description, price, quantity)
- Search items by name (partial match, not case-sensitive)
- Registration, login and logout, with passwords hashed using BCrypt
- Two roles: **admin** and **user**
- User maintenance for admins: search, change roles, reset passwords, delete accounts
- Input validation with success and error messages

## Tech Stack

| Layer | Technology |
| --- | --- |
| Language | Java 17 |
| Framework | Spring boot 3.4 (Spring MVC, Spring Data JPA, Bean Validation ) |
| Views | JSP, JSTL, CSS, JavaScript |
| Database | H2 (default) or MySQL |
| Build | Maven (wrapper included) |
| Tools | Eclipse IDE |

## Project Structure

```
src/main/java/com/app/inventory/
├── config/       Login check and URL settings
├── controller/   Handles web requests
├── service/      Business logic
├── repository/   Database access
├── model/        Item and User entities, with validation rules
└── utils/        Password hashing
src/main/webapp/
├── WEB-INF/jsp/  Pages
└── css/          Stylesheets
```

## Getting Started

You need JDK 17 or newer, and an internet connection for the first build.

```bash
git clone https://github.com/codeprty/inventory.git
cd inventory
```

Run on Windows:

```bash
.\mvnw.cmd spring-boot:run
```

Or in Eclipse: import it as an existing Maven project, right-click the project and select **Maven > Update Project**, then right-click `InventoryApplication.java` and select **Run As > Java Application**.

Then open <http://localhost:8080>.

No database setup is needed. H2 stores its data in the `data/` folder, so it survives restarts. To start fresh, stop the application and delete that folder.

### Using MySQL instead (optional)

Start a MySQL server, set the environment variable `SPRING_PROFILES_ACTIVE` to `mysql`, then run the application. It connects to `localhost:3306` as `root` with no password; set `DB_USERNAME` and `DB_PASSWORD` if yours differ.

## Usage

1. **Register** an account. The first account created becomes the admin.
   - Username: 3 to 50 characters, no spaces.
   - Password: 8 to 64 characters, with an uppercase letter, a lowercase letter, a number and a symbol (`@$!%*?&`). Only letters, numbers and these symbols are allowed.
2. **Log in**, then open the menu button in the top left corner.
3. **New Item** adds an item. Price must be at least 0.01, and a quantity of 0 means out of stock.
4. **All Items** shows the inventory. Search by name, or use **Edit** and **Delete** on a row. Deleting asks for confirmation.
5. **Maintenance** (admins only) manages accounts. To reset a password, edit the user, choose **Generate Temporary Password**, copy it, then **Save**. Admins cannot delete their own account or change their own role.

## Running the Tests

```bash
.\mvnw.cmd test
```

In Eclipse, right-click `InventoryApplicationTests.java` and select **Run As > JUnit Test**. There is currently one test, which checks that the application starts.

## Known Limitations

- No CSRF protection.
- The H2 console (`/h2-console`) is enabled for development, with no database password.
- No limit on repeated login attempts.
- Temporary passwords are not forced to be changed, and users cannot change their own password.
- The item list has no pagination.

## Possible Improvements

- Use Spring Security for login, roles and CSRF protection
- Add tests for the services and controllers
- Add pagination and sorting
- Highlight items that are low or out of stock
