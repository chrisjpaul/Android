package com.nexter.application.posts.models

data class NewPostsModel(
    val `data`: List<Data>,
    val message: String,
    val status: String,
    val statusCode: Int
)

data class Data(
    val comment: String,
    val commentable_id: Any,
    val created_at: String,
    val date: String,
    val id: Int,
    val name: String,
    val post_id: String,
    val replies: List<Any>,
    val report_user_id: Any,
    val reportcount: Any,
    val status: Int,
    val updated_at: String,
    val user: User,
    val user_id: String
)

data class User(
    val age: Any,
    val created_at: String,
    val device_token: String,
    val email: String,
    val email_verified_at: Any,
    val first_name: String,
    val id: Int,
    val image: String,
    val last_name: Any,
    val name: String,
    val social_id: Any,
    val social_type: Any,
    val status: Int,
    val stripe_id: Any,
    val total_follow: String,
    val total_following: String,
    val total_like: String,
    val total_post: String,
    val updated_at: String
)