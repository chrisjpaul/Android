package com.nexter.application.loginmodule.models

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class ResetPassModel {
    @SerializedName("success")
    @Expose
    var success: Boolean? = null

    @SerializedName("message")
    @Expose
    var message: String? = null

    @SerializedName("token")
    @Expose
    var token: Token? = null


    class Token {
        @SerializedName("accessToken")
        @Expose
        var accessToken: String? = null

        @SerializedName("token")
        @Expose
        var token: Token__1? = null
    }


    class Token__1 {
        @SerializedName("id")
        @Expose
        var id: String? = null

        @SerializedName("user_id")
        @Expose
        var userId: Int? = null

        @SerializedName("client_id")
        @Expose
        var clientId: String? = null

        @SerializedName("name")
        @Expose
        var name: String? = null

        @SerializedName("scopes")
        @Expose
        var scopes: List<Any>? = null

        @SerializedName("revoked")
        @Expose
        var revoked: Boolean? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: String? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: String? = null

        @SerializedName("expires_at")
        @Expose
        var expiresAt: String? = null
    }

}