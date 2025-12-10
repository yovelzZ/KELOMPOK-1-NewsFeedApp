package com.example.newsfeedapp

import com.example.newsfeedapp.model.Post
import retrofit2.Call
import retrofit2.http.GET

interface ApiInterface {
    // Menggunakan endpoint "posts" dari Base URL
    @GET("posts")
    fun getPosts(): Call<List<Post>>
}