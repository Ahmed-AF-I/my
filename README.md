# StoreJavaDAL (Data Access Layer)

A Java-based library for managing a store database using Maven and JDBC. This project focuses on a clean Data Access Object (DAO) and Repository pattern structure.

## 🛠 Tech Stack
* **Java:** Version 25 (Temurin).
* **Build Tool:** Maven.
* **Database Driver:** MySQL Connector/J 9.3.0.
* **Utilities:** Lombok (to reduce boilerplate code).

## 📂 Project Structure
* **`data.seniorsteps.db.entity`**: Contains entity classes representing database tables (Category, Sizes).
* **`data.seniorsteps.db.repo`**: Contains the BaseRepo and specialized repositories for CRUD operations.
* **`data.seniorsteps.db.common`**: Contains connection management (`DBConnectionManager`).

## 🚀 Getting Started
1. Create a MySQL database named `store_java`.
2. Open `src/main/java/data/seniorsteps/db/common/DBConnectionManager.java`.
3. Replace the placeholder values (`yourDB`, `Your User`, `Your Password`) with your actual MySQL credentials.
4. Run `mvn clean install` to build the project and manage dependencies.

## 📝 Important Notes
* **Security:** Connection credentials in `DBConnectionManager` are set to placeholders. Never push your actual passwords to a public repository.
* **Status:** The `BaseRepo` class methods are currently defined but not yet implemented (throwing `UnsupportedOperationException`).

## 🛤 Roadmap
- [ ] Implement JDBC logic for CRUD operations in `BaseRepo`.
- [ ] Develop a database initialization script (.sql file).
- [ ] Add Unit Tests for Repository layers.
