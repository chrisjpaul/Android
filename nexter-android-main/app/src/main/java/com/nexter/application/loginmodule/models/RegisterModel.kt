package com.nexter.application.loginmodule.models

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName


class RegisterModel {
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
        @SerializedName("first_name")
        @Expose
        var firstName: String? = null

        @SerializedName("last_name")
        @Expose
        var lastName: String? = null

        @SerializedName("email")
        @Expose
        var email: String? = null

        @SerializedName("device_token")
        @Expose
        var deviceToken: String? = null

        @SerializedName("name")
        @Expose
        var name: String? = null

        @SerializedName("status")
        @Expose
        var status: Int? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: String? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: String? = null

        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("register_id")
        @Expose
        var registerId: String? = null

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