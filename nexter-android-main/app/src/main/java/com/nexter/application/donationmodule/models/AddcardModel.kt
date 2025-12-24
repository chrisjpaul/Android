package com.nexter.application.donationmodule.models

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName


class AddcardModel {
    @SerializedName("data")
    @Expose
    var data: Data? = null

    @SerializedName("status")
    @Expose
    var status: String? = null

    @SerializedName("statusCode")
    @Expose
    var statusCode: Int? = null

    @SerializedName("message")
    @Expose
    var message: String? = null


    class Data {
        @SerializedName("campaign_id")
        @Expose
        var campaignId: String? = null

        @SerializedName("user_id")
        @Expose
        var userId: Int? = null

        @SerializedName("0")
        @Expose
        private var _0: String? = null

        @SerializedName("amount")
        @Expose
        var amount: String? = null

        @SerializedName("txt_id")
        @Expose
        var txtId: String? = null

        @SerializedName("status")
        @Expose
        var status: String? = null

        fun get0(): String? {
            return _0
        }

        fun set0(_0: String?) {
            this._0 = _0
        }
    }

}