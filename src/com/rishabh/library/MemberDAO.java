package com.rishabh.library;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MemberDAO {
    public void addMember(String name,String phone){
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO Member(name,phone) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1,name);
            ps.setString(2,phone);

            ps.executeUpdate();

            System.out.println("Member added succesfully");
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public void viewMembers(){
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM Member";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            System.out.println("\n===== MEMBERS RECORDS =====");
            System.out.println("ID | Name | Phone");
            while(rs.next()){
                System.out.println(
                        rs.getInt("member_id")+" | " +
                                rs.getString("name")+" | " +
                                rs.getString("phone")
                );
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public void searchMember(int memberId){
        try{
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM Member WHERE member_id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1,memberId);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                System.out.println("===== MEMBER FOUND =====");
                System.out.println("Id | Name | Phone");
                System.out.println("--------------------------------");
                System.out.println(
                        rs.getInt("member_id")+ " | " +
                                rs.getString("name") + " | " +
                                rs.getString("phone")

                );
            }
            else{
                System.out.println("Member Does Not Exist!");
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
