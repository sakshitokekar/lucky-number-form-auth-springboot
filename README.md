# 🍀 Lucky Number App — Spring Boot + Form-Based Authentication

> **Built by [Sakshi Tokekar](https://github.com/sakshitokekar)**

---

## 💡 Why This Project Stands Out

This is the simplest possible Spring Security integration — and that's exactly where every developer needs to start.

What looks like a trivial app is actually a **complete, working demonstration of Spring Security's form login flow**: the built-in login page, server-side session creation, URL-based access control, and post-login redirect. No boilerplate shortcuts. No `WebSecurityConfigurerAdapter` (deprecated). Just clean, modern **lambda DSL configuration**.

> Understanding this foundation is what separates developers who copy security configs from those who understand them.

---

## 🎯 What This Project Demonstrates

- **Spring Security Form Login** — Spring's built-in login page, session creation, and success/failure routing, all with zero custom HTML
- **URL-based access control** — `/about` is public, everything else requires authentication; understanding `permitAll()` vs `authenticated()`
- **Post-login redirect** — `defaultSuccessUrl("/gln", true)` forces redirect regardless of the originally requested URL
- **Post-logout redirect** — `logoutSuccessUrl("/about")` controls the user flow after session invalidation
- **`@CrossOrigin` annotation** — controller-level CORS for simple use cases (vs. a global `CorsFilter` bean — knowing when each is appropriate matters)
- **Controller → Service layering** — `@RestController` delegates to `@Service`, keeping business logic separate from HTTP handling
- **Spring Boot auto-configuration** — understanding what Spring Boot does for you and how to override it intentionally

---

## 🔍 Key Design Insight: Form Login vs Basic Auth

| Feature | This Project (Form Login) | Alternative (Basic Auth) |
|---|---|---|
| Login UI | Spring's built-in HTML login page | Custom HTML with `btoa()` encoding |
| Credentials sent as | Form POST body | `Authorization: Basic <base64>` header |
| Session management | Cookie-based server session | Stateless (credentials sent every request) |
| Best suited for | Browser-based web apps | APIs / Postman / mobile clients |
| Logout mechanism | Server invalidates session | Client simply stops sending credentials |

Knowing this trade-off is a core backend interview topic.

---

## 🛠️ Tech Stack

| Layer      | Technology                        |
|------------|-----------------------------------|
| Backend    | Java 17, Spring Boot 4.0.5        |
| Security   | Spring Security 6.x (Form Login)  |
| Build Tool | Apache Maven                      |
| CORS       | `@CrossOrigin` annotation         |
| Container  | Docker (multi-stage build)        |
| Server     | Apache Tomcat (embedded)          |

---

## 📁 Project Structure

```
lucky-number-form-auth-springboot/
├── server/
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/sakshitokekar/LuckyNumber/
│       │   ├── LuckyNumberApplication.java    # Entry point
│       │   ├── LuckyNumberController.java     # REST endpoints + @CrossOrigin
│       │   ├── LuckyNumberService.java        # Business logic
│       │   └── SecurityConfig.java            # Form login configuration
│       └── resources/
│           └── application.properties
├── Dockerfile
├── .env
├── .env.example
├── .gitignore
└── README.md
```

---

## 🚀 How to Run Locally

### Prerequisites
- Java 17+
- Maven 3.8+
- A web browser

### Start the Backend
```bash
cd server
mvn spring-boot:run
```

Open **http://localhost:8080/gln** — Spring Security will redirect you to its built-in login page automatically.

Default credentials (from `application.properties`):
- Username: `user`
- Password: `password`

After login, you'll be redirected to `/gln` to see your lucky number. Visit `/about` without logging in — it's public.

---

## 🐳 Docker Instructions

```bash
# Build
docker build -t lucky-number-form-auth .

# Run
docker run -p 8080:8080 lucky-number-form-auth
```

---

## 🔌 REST API Endpoints

| Method | Endpoint  | Auth Required | Description                        |
|--------|-----------|---------------|------------------------------------|
| GET    | `/about`  | ❌ No          | Public endpoint — returns app info |
| GET    | `/gln`    | ✅ Yes         | Returns a random lucky number      |
| POST   | `/login`  | ❌ No          | Spring's built-in login processor  |
| POST   | `/logout` | ✅ Yes         | Invalidates session, redirects     |

---

## 🧠 Key Learning Outcomes

1. **Spring Security auto-configuration** — Spring Boot wires up a complete login flow with zero code; this project shows how to customize it intentionally
2. **`defaultSuccessUrl` with `alwaysUse=true`** — understanding the difference between respecting the originally requested URL vs always redirecting to a fixed destination
3. **`@CrossOrigin` vs `CorsFilter` bean** — annotation-level CORS is convenient but coarse; a global `CorsFilter` bean gives more control. Knowing when to use which is a real interview topic
4. **Session-based vs stateless auth** — form login creates a server-side session; understanding its implications for scalability sets the foundation for JWT/token-based auth
5. **Modern Spring Security lambda DSL** — no deprecated `WebSecurityConfigurerAdapter`; this is the current standard pattern

---

## 👩‍💻 Author

**Sakshi Tokekar**
GitHub: [@sakshitokekar](https://github.com/sakshitokekar)
