# ClinicFlow

## installing
### backend
```bash
cd clinicflow-backend
mvn clean install
```

#### run with H2 (default)
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

#### run with MySQL
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```
### frontend
```bash
cd clinicflow-frontend
npm install
```

### compile without test
```
cd .\clinicflow-backend\
mvn clean install -DskipTests
```

### running backen
```
cd .\clinicflow-backend\
mvn spring-boot:run
```