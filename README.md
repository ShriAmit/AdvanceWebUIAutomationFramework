# Selenium + REST-assured Framework Starter (Java, TestNG, Maven)

## Quick start
1. Install JDK 17+ and Maven.
2. Clone or unzip this project.
3. Edit configuration in `src/main/resources/config.properties` if needed.
4. Run:
   - mvn -Denv=qa -Dheadless=false clean test
5. To generate Allure report (if Allure CLI installed):
   - mvn allure:serve

## Notes
- Web test uses https://the-internet.herokuapp.com/login with credentials:
  username: tomsmith
  password: SuperSecretPassword!
- API tests use https://reqres.in for sample endpoints.
