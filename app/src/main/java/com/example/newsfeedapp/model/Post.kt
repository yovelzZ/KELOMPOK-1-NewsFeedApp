package com.example.newsfeedapp.model

data class Post(
    val userId: Int,
    val id: Int,
    val title: String, // Data Judul (String)
    val body: String   // Data Body (String)
)