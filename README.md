# DesiBazaar: Secure E-Commerce Backend (Capstone Project)

A **secure, scalable, and clean-architecture** backend system for an e-commerce platform, built using **Java Spring Boot**. This project focuses on **secure user management with hierarchical roles** and **category management**, serving as a solid foundation for a full-featured online store.

The system emphasizes **security best practices**, **maintainability**, and **extensibility** while keeping the implementation simple and fully runnable locally without any external paid services.

## 🚀 Features

- **Hierarchical Role-Based User Management**
    - `SUPER_ADMIN`: One-time creation, can create Admins
    - `ADMIN`: Can create regular Users and manage categories
    - `USER`: Standard customer role (ready for future cart/order features)
- **Secure JWT Authentication**
    - Stateless sessions
    - BCrypt password hashing
    - Custom JWT filter and utility
- **Category Management**
    - Full CRUD operations
    - Public read access (anyone can view categories)
    - Admin-only create/update/delete (protected via `@PreAuthorize`)
    - Soft delete support
    - Automatic auditing (createdAt/updatedAt timestamps)
- **Clean Architecture & Best Practices**
    - Layered design: Controllers → Services → Repositories → Entities → DTOs
    - Lombok for reduced boilerplate
    - Input validation with `@Valid`
    - Global auditing with `@EnableJpaAuditing`
    - BaseModel inheritance for shared fields

## 🛠 Tech Stack

- **Java 21**
- **Spring Boot 3.x**
- **Spring Data JPA (Hibernate)**
- **MySQL**
- **Spring Security**
- **JJWT** (JSON Web Tokens)
- **Lombok**
- **Maven**

## 📂 Project Structure
```
└── com
    └── harinagarjuna
        └── ecommerce
            ├── advice
            │   └── ControllerAdvice.java
            ├── category
            │   ├── Category.java
            │   ├── CategoryController.java
            │   ├── CategoryRepository.java
            │   ├── CategoryService.java
            │   ├── CategoryServiceImpl.java
            │   └── dtos
            │       ├── CategoryRequestDTO.java
            │       └── CategoryResponseDTO.java
            ├── common
            │   ├── dtos
            │   │   └── ErrorDTO.java
            │   ├── exception
            │   │   └── ResourceNotFoundException.java
            │   └── model
            │       └── BaseModel.java
            ├── configs
            │   ├── ApplicationConfiguration.java
            │   ├── AuditConfig.java
            │   ├── JwtAuthenticationFilter.java
            │   ├── JwtUtil.java
            │   └── SecurityConfig.java
            ├── product
            │   ├── dtos
            │   │   ├── ProductRequestDTO.java
            │   │   └── ProductResponseDTO.java
            │   ├── Product.java
            │   ├── ProductController.java
            │   ├── ProductRepository.java
            │   ├── ProductService.java
            │   └── ProductServiceImpl.java
            ├── ScalerBackendCapstoneApplication.java
            └── user
                ├── dtos
                │   ├── ChangePasswordRequestDTO.java
                │   ├── LoginRequestDTO.java
                │   ├── LoginResponseDTO.java
                │   ├── UserRequestDTO.java
                │   └── UserResponseDTO.java
                ├── User.java
                ├── UserController.java
                ├── UserRepository.java
                ├── UserService.java
                └── UserServiceImpl.java
```

## 🔐 Security Design

- Initial SuperAdmin created via public endpoint (to be disabled after first use)
- All subsequent user creation controlled by higher roles
- Method-level security using `@PreAuthorize`
- Stateless JWT authentication (no sessions)
- Passwords securely hashed with BCrypt

## 📌 API Endpoints

### User & Authentication
| Method | Endpoint                     | Description                        | Access                    |
|--------|------------------------------|------------------------------------|---------------------------|
| POST   | `/api/v1/users/super-admin`  | Create first SuperAdmin (one-time) | Public (remove after use) |
| POST   | `/api/v1/users/auth/login`   | Login → returns JWT                | Public                    |
| POST   | `/api/v1/users/admin`        | Create Admin                       | SuperAdmin only           |
| POST   | `/api/v1/users/user`         | Create regular User                | Admin/SuperAdmin          |
| GET    | `/api/v1/users/profile/{id}` | View profile                       | Authenticated             |
| PUT    | `/api/v1/users/profile/{id}` | Update profile                     | Authenticated             |

### Category Management
| Method | Endpoint                  | Description                       | Access                  |
|--------|---------------------------|-----------------------------------|-------------------------|
| GET    | `/api/v1/category`        | List all categories               | Public                  |
| GET    | `/api/v1/category/{id}`   | Get category by ID                | Public                  |
| POST   | `/api/v1/category`        | Create category                   | Admin/SuperAdmin        |
| PUT    | `/api/v1/category/{id}`   | Update category                   | Admin/SuperAdmin        |
| DELETE | `/api/v1/category/{id}`   | Soft delete category              | Admin/SuperAdmin        |

### Product Management
| Method | Endpoint                | Description                         | Access                  |
|--------|-------------------------|-------------------------------------|-------------------------|
| GET    | `/api/v1/products`      | List all products                   | Public                  |
| GET    | `/api/v1/products/{id}` | Get product by ID                   | Public                  |
| POST   | `/api/v1/products`      | Create product                      | Admin/SuperAdmin        |
| PUT    | `/api/v1/products/{id}` | Update product                      | Admin/SuperAdmin        |
| DELETE | `/api/v1/products/{id}` | Soft delete product                 | Admin/SuperAdmin        |

## 🚀 How to Run Locally

1. **Clone the repository**
   ```sh
   git clone <your-repo-url>
   cd scaler-backend-capstone

Set up MySQL
Create database: CREATE DATABASE ecommerce;
Update src/main/resources/application.properties:
```
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.datasource.username=root
spring.datasource.password=your-password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

jwt.secret=your-very-long-random-secret-key-here
jwt.expiration=36000000  # 10 hours
```

Run the application
```
./mvnw spring-boot:run
```
Initial Setup Flow
POST /api/v1/users/super-admin → Create SuperAdmin
POST /api/v1/users/auth/login → Get JWT
Use SuperAdmin JWT to create Admins and manage categories


🔒 Security Notes

After creating the SuperAdmin, remove the /super-admin endpoint or its permitAll() rule.
All protected endpoints require a valid Authorization: Bearer <jwt-token> header.
Use tools like Postman to test authentication flow.

🎯 Future Enhancements

Product management module
Shopping cart and order processing
Pagination & advanced search
Email notifications
Refresh token support

🙏 Acknowledgments
Special thanks to Nikhil Jain and the entire Scaler team for their excellent guidance and support throughout this capstone journey.

Built as part of Scaler Backend Capstone Project

December 2025