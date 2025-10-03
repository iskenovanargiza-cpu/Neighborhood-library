package com.pluralsight;

public class Book {
    private int id;
    private String isbn;
    private String title;
    private boolean isCheckOut;
    private String checkedOutTo;


    public Book(int id, String isbn, String title, boolean isCheckOut, String checkedOutTo) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.isCheckOut = isCheckOut;
        this.checkedOutTo = checkedOutTo;

    } //METHOD
    public void checkOut(String userName) {
        setCheckedOutTo(userName);
        System.out.println("Here is the check out:" + this.id);

    } //METHOD
    public void checkIn() {
    }
    //GETTERS
    public int getId() {
        return id;
    }
    public String getIsbn() {
        return isbn;
    }
    public String getTitle() {
        return title;
    }
    public boolean isCheckOut() {
        return isCheckOut;
    }
    public String getCheckedOutTo() {
        return checkedOutTo;

    } //SETTERS
    public void setId(int id) {
        this.id = id;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setCheckOut(boolean checkOut) {
        isCheckOut = checkOut;
    }
    public void setCheckedOutTo(String checkedOutTo) {
        this.checkedOutTo = checkedOutTo;
    }
}

