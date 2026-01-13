# Document360 Drive API – Folder Management

## 📌 Overview
This project demonstrates how to interact with the **Document360 Drive API** to perform basic folder operations as part of an API assessment task.

The application covers:
- Fetching all folders
- Creating a new folder
- Handling API limitations (update not supported)
- Deleting a folder
- Logging requests and responses for clarity

The focus is on **clean API integration, error handling, and clear understanding of API behavior**, rather than just CRUD operations.

---

## 🛠️ Language & Tools Used

- **Language:** Java (Java 11+)
- **HTTP Client:** `java.net.http.HttpClient`
- **API:** Document360 Drive API (v2)
- **Tools:**
  - JDK 11 or above
  - IDE (IntelliJ IDEA / VS Code / Eclipse)
  - Maven or Gradle (optional)

---

## ▶️ Steps to Run the Project

### 1️⃣ Prerequisites
- Java 11 or later installed
- Valid **Document360 API Token**
- User ID from Document360 account

---

### 2️⃣ Configure API Details
Update the `Config.java` file with your credentials:

```java
public class Config {
    public static final String BASE_URL = "https://apihub.document360.io/v2/Drive/Folders";
    public static final String API_TOKEN = "YOUR_API_TOKEN";
    public static final String USER_ID = "YOUR_USER_ID";
}
