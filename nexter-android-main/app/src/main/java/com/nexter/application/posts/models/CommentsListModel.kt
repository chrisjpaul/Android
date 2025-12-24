package com.nexter.application.posts.models

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class CommentsListModel {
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

    class Datum {
        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("post_id")
        @Expose
        var postId: String? = null

        @SerializedName("user_id")
        @Expose
        var userId: String? = null

        @SerializedName("commentable_id")
        @Expose
        var commentableId: Any? = null

        @SerializedName("name")
        @Expose
        var name: String? = null

        @SerializedName("comment")
        @Expose
        var comment: String? = null

        @SerializedName("report_user_id")
        @Expose
        var reportUserId: Any? = null

        @SerializedName("status")
        @Expose
        var status: Int? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: String? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: String? = null

        @SerializedName("reportcount")
        @Expose
        var reportcount: Any? = null

        @SerializedName("replies")
        @Expose
        var replies: List<Reply>? = null
    }


    class Reply {
        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("post_id")
        @Expose
        var postId: String? = null

        @SerializedName("user_id")
        @Expose
        var userId: String? = null

        @SerializedName("commentable_id")
        @Expose
        var commentableId: String? = null

        @SerializedName("name")
        @Expose
        var name: String? = null

        @SerializedName("comment")
        @Expose
        var comment: String? = null

        @SerializedName("report_user_id")
        @Expose
        var reportUserId: Any? = null

        @SerializedName("status")
        @Expose
        var status: Int? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: String? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: String? = null

        @SerializedName("reportcount")
        @Expose
        var reportcount: Any? = null
    }
}