package com.rishabh.library;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class IssueDAO {
    public void issueBook(int bookId,int memberId){
        try{
            Connection con = DBConnection.getConnection();

            String checkBookQuery = "SELECT quantity FROM Books WHERE book_id = ?";

            PreparedStatement checkBookPs = con.prepareStatement(checkBookQuery);

            checkBookPs.setInt(1,bookId);

            ResultSet bookRs = checkBookPs.executeQuery();

            if (bookRs.next()){
                int quantity = bookRs.getInt("quantity");

                if(quantity > 0){

                    String checkMemberQuery = "SELECT member_id FROM Member WHERE member_id = ?";
                    PreparedStatement memberPs = con.prepareStatement(checkMemberQuery);
                    memberPs.setInt(1,memberId);
                    ResultSet memberRs = memberPs.executeQuery();

                    if(memberRs.next()) {

                        String issueQuery = "INSERT INTO Issued_Books(book_id,member_id,issue_date) VALUES (?,?,CURDATE())";

                        PreparedStatement ps = con.prepareStatement(issueQuery);

                        ps.setInt(1, bookId);

                        ps.setInt(2, memberId);

                        String updateQuery = "UPDATE Books SET quantity = quantity - 1 WHERE book_id = ?";

                        PreparedStatement updatePs = con.prepareStatement(updateQuery);

                        ps.executeUpdate();

                        updatePs.setInt(1, bookId);

                        updatePs.executeUpdate();

                        System.out.println("Book Issued Successfully!");

                            }else {
                                System.out.println("Member Does Not Exist!");
                            }

                } else {

                    System.out.println("Book Not Available!");

                            }

            } else {

                System.out.println("Book Not Found!");

            }

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public void viewIssuedBooks(){
        try{
            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT i.issue_id, b.title, m.name, i.issue_date " +
                            "FROM Issued_Books i " +
                            "JOIN Books b ON i.book_id = b.book_id " +
                            "JOIN Member m ON i.member_id = m.member_id";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== ISSUED BOOKS RECORDS =====");
            System.out.println("Issue ID | Book Title | Member Name | Issue Date");
            System.out.println("--------------------------------------------");

            while(rs.next()){
                System.out.println(
                        rs.getInt("issue_id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("name") + " | " +
                                rs.getDate("issue_date")
                );
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public void returnBook(int issueId){
        try{
            Connection con = DBConnection.getConnection();

            String query = "SELECT book_id FROM Issued_Books WHERE issue_id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1,issueId);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                int bookId = rs.getInt("book_id");
                String deleteQuery = "DELETE FROM Issued_Books WHERE issue_id = ?";
                String updateQuery = "UPDATE Books SET quantity = quantity + 1  WHERE book_id = ? ";

                PreparedStatement deletePs = con.prepareStatement(deleteQuery);
                PreparedStatement updatePs = con.prepareStatement(updateQuery);

                deletePs.setInt(1,issueId);
                updatePs.setInt(1,bookId);

                deletePs.executeUpdate();
                updatePs.executeUpdate();

                System.out.println("Book Returned Successfully!");
            }
            else{
                System.out.println("Issue Record Not Found!");            }

        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

}
