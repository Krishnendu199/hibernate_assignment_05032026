package com;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="Book_Information")
public class BookInformation {
	
@Id
@Column(name = "Book_Id")
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int bookId;
@Column(name = "Book_Title",nullable = false)
private String title;
@Column(name = "Book_Author",nullable = false)
private String author;
@Column(name = "Book_Price",nullable = false)
private double price;

public BookInformation() {}

public BookInformation(int bookId, String title, String author, double price) {
this.bookId = bookId;
this.title = title;
this.author = author;
this.price = price;
}

public int getBookId() {
return bookId;
}

public void setBookId(int bookId) {
this.bookId = bookId;
}

public String getTitle() {
return title;
}

public void setTitle(String title) {
this.title = title;
}

public String getAuthor() {
return author;
}

public void setAuthor(String author) {
this.author = author;
}

public double getPrice() {
return price;
}

public void setPrice(double price) {
this.price = price;
}
}