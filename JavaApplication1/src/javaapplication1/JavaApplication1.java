/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication1;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class JavaApplication1 {
    
    public static void main(String[] args) throws SQLException{
        Connection connection;
        Statement statment;
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JavaApplication1.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        connection = DriverManager.getConnection("jdbc:sqlite:D:\\269058\\student.db");
        System.out.println("Database connection succeeded");
        try{
        statment = connection.createStatement();
        ResultSet resultSet = statment.executeQuery("SELECT * FROM LogTable;");
        System.out.println("********Printing the Content of Database*********");
        while(resultSet.next()){
           String username = resultSet.getString("LoginID");
           String password = resultSet.getString("Password");
           System.out.println ("LoginID : " + username + "password : " + password);
           
        }
        }catch(SQLException e){
            e.printStackTrace();
        }
        
    }
    
}
