package com.rishabh.library;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        BookDAO bookDao = new BookDAO();
        MemberDAO memberDao = new MemberDAO();
        IssueDAO issueDao = new IssueDAO();
        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add Member");
            System.out.println("4. View Members");
            System.out.println("5. Issue Book");
            System.out.println("6. View Issued Books");
            System.out.println("7. Return Book");
            System.out.println("8. Search Book");
            System.out.println("9. Search Member");
            System.out.println("10. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch(choice){
                case 1 :
                    System.out.println("Enter Book Title : ");
                    String title = sc.nextLine();

                    System.out.println("Enter Book Author : ");
                    String author = sc.nextLine();

                    System.out.println("Enter Book Quantity : ");
                    int quantity = Integer.parseInt(sc.nextLine());
                    if(quantity < 0){
                        System.out.println("Quantity cannot be negative");
                        break;
                    }
                    bookDao.addBook(title,author,quantity);
                    break;

                case 2 :
                    bookDao.viewBooks();
                    break;

                case 3 :
                    System.out.println("Enter Member Name : ");
                    String name = sc.nextLine();

                    System.out.println("Enter Member Phone Number : ");
                    String phone = sc.nextLine();

                    memberDao.addMember(name,phone);
                    break;

                case 4 :
                    memberDao.viewMembers();
                    break;

                case 5 :
                    System.out.println("Enter Book ID to Issue: ");
                    int bookId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Member ID : ");
                    int memberId = Integer.parseInt(sc.nextLine());

                    issueDao.issueBook(bookId,memberId);
                    break;

                case 6 :
                    issueDao.viewIssuedBooks();
                    break;

                case 7 :
                    System.out.println("Enter the Issue ID of the Book to return : ");
                    int issueId = Integer.parseInt(sc.nextLine());

                    issueDao.returnBook(issueId);
                    break;

                case 8 :
                    System.out.println("Enter Book ID to Search: ");
                    bookId = Integer.parseInt(sc.nextLine());
                    bookDao.searchBook(bookId);
                    break;

                case 9 :
                    System.out.println("Enter Member ID to Search: ");
                    memberId = Integer.parseInt(sc.nextLine());
                    memberDao.searchMember(memberId);
                    break;

                case 10 :
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
