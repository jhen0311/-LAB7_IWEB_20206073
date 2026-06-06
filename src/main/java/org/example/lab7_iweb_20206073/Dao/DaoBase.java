package org.example.lab7_iweb_20206073.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public abstract class DaoBase {

        private Connection connection;
        public DaoBase(){
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/Veterinaria",
                        "root",
                        "root"
                );
            }catch(Exception e){
                e.printStackTrace();
            }
        }

        public Connection getConnection(){
            return connection;
        }

    // métodos abstractos para creacion y borrado de cualquier entidad
    public abstract void crear(Object obj);

    public abstract void borrar(int id);


}






