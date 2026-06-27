package org.example.designprinciples.DependencyInversion;

public class GoodDIP {
    static void main() {
        GoodUserService mdbUS = new GoodUserService(new GoodMySQLDatabase());
        mdbUS.saveUser("Jack");
        GoodUserService mdbUS2 = new GoodUserService(new GoodPostgreSQLDatabase());
        mdbUS2.saveUser("Chaitanya");
    }
}

interface Database{
    void save(String name);
}

class GoodMySQLDatabase implements Database{
    @Override
    public void save(String name) {
        System.out.println("Saving "+name+" to MySQL");
    }
}

class GoodPostgreSQLDatabase implements Database{
    @Override
    public void save(String name) {
        System.out.println("Saving "+name+" to PostgreSQL");
    }
}

class GoodUserService{
    private Database db;

    GoodUserService(Database db){
        this.db = db;
    }

    void saveUser(String name){
        db.save(name);
    }
}
