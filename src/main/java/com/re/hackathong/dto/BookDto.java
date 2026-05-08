package com.re.hackathong.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class BookDto {
    private Long id;

    @NotBlank(message = "Title không được để trống")
    @Size(min = 3, max = 100)
    private String title;

    @NotBlank(message = "Author không được để trống")
    private String author;

    @Min(value = 0, message = "Số lượng không được nhỏ hơn 0")
    private Integer quantity; // Giữ nguyên Integer

    private String coverImage;

    public BookDto() {
    }

    // SỬA: int -> Integer trong Constructor
    public BookDto(Long id, String title, String author, Integer quantity, String coverImage) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
        this.coverImage = coverImage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    // SỬA QUAN TRỌNG: int -> Integer ở kiểu trả về
    public Integer getQuantity() {
        return quantity;
    }

    // SỬA: int -> Integer ở tham số truyền vào
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }
}