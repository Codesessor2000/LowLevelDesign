package org.example.designprinciples.DependencyInversion;

public class DIViolation {
    static void main() {

        UserService userService = new UserService();
        userService.saveUser("Chaitanya");
    }
}

class MySQLDatabase{
    void save(String name){
        System.out.println("Saving "+name+" to MySQL database...");
    }
}

class UserService{
    private MySQLDatabase mySQLDatabase = new MySQLDatabase();
    void saveUser(String name){
        mySQLDatabase.save(name);
    }
}
