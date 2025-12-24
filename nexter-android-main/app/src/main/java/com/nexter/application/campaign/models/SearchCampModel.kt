package com.nexter.application.campaign.models

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class SearchCampModel {
    @SerializedName("success")
    @Expose
    var success: Boolean? = null

    @SerializedName("searchCampaign")
    @Expose
    var searchCampaign: List<SearchCampaign>? = null

    @SerializedName("meta")
    @Expose
    var meta: Meta? = null


    class SearchCampaign {
        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("status")
        @Expose
        var status: String? = null

        @SerializedName("users_id")
        @Expose
        var usersId: String? = null

        @SerializedName("title")
        @Expose
        var title: String? = null

        @SerializedName("slug")
        @Expose
        var slug: String? = null

        @SerializedName("image")
        @Expose
        var image: String? = null

        @SerializedName("type")
        @Expose
        var type: Any? = null

        @SerializedName("description")
        @Expose
        var description: String? = null

        @SerializedName("address")
        @Expose
        var address: String? = null

        @SerializedName("city")
        @Expose
        var city: Any? = null

        @SerializedName("country")
        @Expose
        var country: Any? = null

        @SerializedName("zipcode")
        @Expose
        var zipcode: Any? = null

        @SerializedName("lat")
        @Expose
        var lat: Any? = null

        @SerializedName("long")
        @Expose
        var long: Any? = null

        @SerializedName("amount")
        @Expose
        var amount: String? = null

        @SerializedName("start_date")
        @Expose
        var startDate: String? = null

        @SerializedName("last_date")
        @Expose
        var lastDate: String? = null

        @SerializedName("campaign_for")
        @Expose
        var campaignFor: Any? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: String? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: String? = null

        @SerializedName("received_total")
        @Expose
        var receivedTotal: Int? = null

        @SerializedName("received_percentage")
        @Expose
        var receivedPercentage: Any? = null

        @SerializedName("user")
        @Expose
        var user: User? = null
    }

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
        var image: String? = null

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

        @SerializedName("stripe_id")
        @Expose
        var stripeId: String? = null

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
        var deviceToken: String? = null
    }

    class Meta {
        @SerializedName("total")
        @Expose
        var total: Int? = null

        @SerializedName("currentPage")
        @Expose
        var currentPage: Int? = null

        @SerializedName("perPage")
        @Expose
        var perPage: Int? = null
    }
}