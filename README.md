# ABC Company HR Manage

Jakarta EE practical exam project for employee CRUD, search, validation, and MySQL persistence.

## Database

Run `database.sql` in MySQL. The project uses:

- Database: `hr_manage`
- Table: `employee`
- Default JDBC user: `root`
- Default JDBC password: empty

If your MySQL password is different, update `src/main/java/com/abccompany/hr/util/DBUtil.java`.

## Run

Build with Maven:

```bash
mvn clean package
```

Deploy `target/hr-manage.war` to a Jakarta EE compatible server such as Apache Tomcat 10.1.

Main page:

```text
http://localhost:8080/hr-manage/employees
```
