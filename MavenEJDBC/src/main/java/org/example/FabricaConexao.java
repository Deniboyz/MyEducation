package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Properties;

public class FabricaConexao {

    private static Connection conexao;

    public static void conectar(){

        if(conexao==null){
            String url = "jdbc:postgresql://localhost:5432/postgres";
            Properties props = new Properties();
            props.setProperty("user", "postgres");
            props.setProperty("password", "postgres");
            props.setProperty("ssl", "false");
            System.out.println("Connecting to database...");
            try{
                conexao = DriverManager.getConnection(url, props);
                System.out.println("Connected to database");
            }catch(Exception ex){
                ex.printStackTrace();
            }
        }
    }

    public static Connection getConexao() {
        return conexao;
    }
}
