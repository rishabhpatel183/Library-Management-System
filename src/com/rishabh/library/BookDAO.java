package com.rishabh.library;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookDAO {
    public void addBook(String title,String author,int quantity){

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO Books(title,author,quantity) VALUES(?,?,?);";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1,title);
            ps.setString(2,author);
            ps.setInt(3,quantity);

            ps.executeUpdate();

            System.out.println("Book Added Successfuly!");
        }

        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewBooks(){
        try{
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM Books";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== BOOK RECORDS =====");
            System.out.println("ID | Title | Author | Quantity");


            while(rs.next()) {
                System.out.println(
                        rs.getInt("book_id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getInt("quantity")
                );
            }
        }

        catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void searchBook(int bookId){
        try{
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM Books WHERE book_id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1,bookId);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                System.out.println("===== BOOK FOUND =====");
                System.out.println("Id | Title | Author | Quantity");
                System.out.println("--------------------------------");
                System.out.println(
                        rs.getInt("book_id")+ " | " +
                        rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getInt("quantity")
                );
            }
            else{
                System.out.println("Book Does Not Exist!");
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
