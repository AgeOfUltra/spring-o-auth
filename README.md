# spring-o-auth

Spring Boot application demonstrating OAuth2 login with Google using Spring Security.

## Tech Stack
- **Java**: 17
- **Spring Boot**: 3.5.5
- **Build**: Maven
- **Dependencies**: Spring Security, OAuth2 Client, Web, Lombok (optional), Test starters

## Prerequisites
1. Java 17+ installed (verify with `java -version`).
2. Maven 3.9+ installed or use the Maven Wrapper (`mvnw`).
3. A Google Cloud project with an OAuth 2.0 Client ID.
   - Configure Authorized redirect URI: `http://localhost:8080/login/oauth2/code/google`.

## Configure Credentials
You can supply credentials via environment variables (recommended) or properties. Avoid committing secrets to source control.

- Application properties used by this app:
  - `spring.security.oauth2.client.registration.google.client-id`
  - `spring.security.oauth2.client.registration.google.client-secret`
  - `spring.security.oauth2.client.registration.google.scope` (e.g., `openid,profile,email`)
  - `spring.security.oauth2.client.registration.google.redirect-uri`
  - `spring.security.oauth2.client.provider.google.authorization-uri`
  - `spring.security.oauth2.client.provider.google.token-uri`
  - `spring.security.oauth2.client.provider.google.user-info-uri`

### Option A: Environment variables (Windows PowerShell)
```powershell
# Replace ... with your real values
$env:SPRING_SECURITY_OAUTH2_CLIENT_REGISTRATION_GOOGLE_CLIENT_ID = "..."
$env:SPRING_SECURITY_OAUTH2_CLIENT_REGISTRATION_GOOGLE_CLIENT_SECRET = "..."
$env:SPRING_SECURITY_OAUTH2_CLIENT_REGISTRATION_GOOGLE_SCOPE = "openid,profile,email"
$env:SPRING_SECURITY_OAUTH2_CLIENT_REGISTRATION_GOOGLE_REDIRECT_URI = "http://localhost:8080/login/oauth2/code/google"

$env:SPRING_SECURITY_OAUTH2_CLIENT_PROVIDER_GOOGLE_AUTHORIZATION_URI = "https://accounts.google.com/o/oauth2/v2/auth"
$env:SPRING_SECURITY_OAUTH2_CLIENT_PROVIDER_GOOGLE_TOKEN_URI = "https://oauth2.googleapis.com/token"
$env:SPRING_SECURITY_OAUTH2_CLIENT_PROVIDER_GOOGLE_USER_INFO_URI = "https://www.googleapis.com/oauth2/v3/userinfo"
```

### Option B: application.yml (not recommended for real secrets)
`src/main/resources/application.yml` already contains the properties. Replace values locally but do not commit sensitive data.

## Run the App
1. Using Maven Wrapper (recommended):
   ```powershell
   .\mvnw spring-boot:run
   ```
2. Using Maven:
   ```powershell
   mvn spring-boot:run
   ```
3. Build a jar and run:
   ```powershell
   mvn -DskipTests package
   java -jar target/spring-o-auth-0.0.1-SNAPSHOT.jar
   ```

App starts on `http://localhost:8080`.

## How to Sign In with Google
- Initiate login by visiting: `http://localhost:8080/oauth2/authorization/google`
- After successful login, Spring Security redirects to the default target (usually `/`).

## Troubleshooting
- **redirect_uri_mismatch**: Ensure Google OAuth Client has `http://localhost:8080/login/oauth2/code/google` configured as an Authorized redirect URI.
- **403 / Access Denied**: Confirm the Google account is allowed by your OAuth consent screen and scopes.
- **Verbose security logs**: Logging for Spring Security is enabled at DEBUG in `application.yml` to help diagnose issues.

## Project Structure (key parts)
```
src/
  main/
    java/ ... (application code)
    resources/
      application.yml  # OAuth2 client/provider config and logging
pom.xml                # Maven + Spring Boot 3.5.5, Java 17
```

## Testing
Run unit tests:
```powershell
mvn test
```

## Notes on Secrets
- Do not commit client secrets. Prefer environment variables or a local, ignored config file (e.g., `application-local.yml`).
- Consider using Spring profiles and a `.gitignore` rule for local-only files.