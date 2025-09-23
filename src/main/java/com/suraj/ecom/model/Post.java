package com.suraj.ecom.model;

import lombok.Data;

//This DTO matches the JSON structure from https://jsonplaceholder.typicode.com/posts
@Data
public class Post {
 private Long userId;
 private Long id;
 private String title;
 private String body;
}
