package com.nexter.application.loginmodule.models

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class LoginModel {
    @SerializedName("status")
    @Expose
    var status: String? = null

    @SerializedName("statusCode")
    @Expose
    var statusCode: Int? = null

    @SerializedName("message")
    @Expose
    var message: String? = null

    @SerializedName("data")
    @Expose
    var data: Data? = null


    class User {
        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("name")
        @Expose
        var name: String? = null

        @SerializedName("first_name")
        @Expose
        var firstName: String? = null

        @SerializedName("last_name")
        @Expose
        var lastName: String? = null

        @SerializedName("email")
        @Expose
        var email: String? = null

        @SerializedName("email_verified_at")
        @Expose
        var emailVerifiedAt: Any? = null

        @SerializedName("social_id")
        @Expose
        var socialId: Any? = null

        @SerializedName("social_type")
        @Expose
        var socialType: Any? = null

        @SerializedName("image")
        @Expose
        var image: Any? = null

        @SerializedName("age")
        @Expose
        var age: Any? = null

        @SerializedName("total_follow")
        @Expose
        var totalFollow: String? = null

        @SerializedName("total_following")
        @Expose
        var totalFollowing: String? = null

        @SerializedName("total_like")
        @Expose
        var totalLike: String? = null

        @SerializedName("total_post")
        @Expose
        var totalPost: String? = null

        @SerializedName("status")
        @Expose
        var status: Int? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: String? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: String? = null

        @SerializedName("device_token")
        @Expose
        var deviceToken: Any? = null


        @SerializedName("stripe_id")
        @Expose
        var stripeId: String? = null
    }


    class Data {
        @SerializedName("token")
        @Expose
        var token: String? = null

        @SerializedName("user")
        @Expose
        var user: User? = null

        @SerializedName("is_blocked")
        @Expose
        var isBlocked: Boolean? = null
    }

}