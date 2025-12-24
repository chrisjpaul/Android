package com.nexter.application.posts.models

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.nexter.application.posts.models.CommentsListModel.Datum

class PostsModel:java.io.Serializable {
    @SerializedName("data")
    @Expose
    var data: List<Datum>? = null

    @SerializedName("status")
    @Expose
    var status: String? = null

    @SerializedName("statusCode")
    @Expose
    var statusCode: Int? = null

    @SerializedName("message")
    @Expose
    var message: String? = null


    class PostImage :java.io.Serializable{
        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("uid")
        @Expose
        var uid: String? = null

        @SerializedName("post_id")
        @Expose
        var postId: String? = null

        @SerializedName("item_name")
        @Expose
        var itemName: String? = null

        @SerializedName("extension")
        @Expose
        var extension: String? = null

        @SerializedName("type")
        @Expose
        var type: Any? = null

        @SerializedName("status")
        @Expose
        var status: Int? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: Any? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: Any? = null
    }

    class Datum :java.io.Serializable{
        @SerializedName("post_like")
        @Expose
        var postLike: Boolean? = null

        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("title")
        @Expose
        var title: String? = null

        @SerializedName("description")
        @Expose
        var description: String? = null

        @SerializedName("total_like")
        @Expose
        var totalLike: String? = null

        @SerializedName("total_comment")
        @Expose
        var totalComment: String? = null

        @SerializedName("total_share")
        @Expose
        var totalShare: String? = null

        @SerializedName("post_images")
        @Expose
        var postImages: List<PostImage>? = null

        @SerializedName("user")
        @Expose
        var user: Any? = null
    }
}