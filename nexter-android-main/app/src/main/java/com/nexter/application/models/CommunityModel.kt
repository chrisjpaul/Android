import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.nexter.application.profile.models.MycampaignModel.UserCompaign


class CommunityModel :java.io.Serializable{
    @SerializedName("success")
    @Expose
    var success: Boolean? = null

    @SerializedName("userCompaigns")
    @Expose
    var userCompaigns: List<UserCompaign>? = null

    @SerializedName("meta")
    @Expose
    var meta: Meta? = null


    class Meta:java.io.Serializable {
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


    class UserCompaign:java.io.Serializable {
        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("status")
        @Expose
        var status: Int? = null

        @SerializedName("title")
        @Expose
        var title: String? = null

        @SerializedName("image")
        @Expose
        var image: String? = null

        @SerializedName("description")
        @Expose
        var description: String? = null

        @SerializedName("address")
        @Expose
        var address: String? = null

        @SerializedName("city")
        @Expose
        var city: String? = null

        @SerializedName("country")
        @Expose
        var country: String? = null

        @SerializedName("zipcode")
        @Expose
        var zipcode: String? = null

        @SerializedName("lat")
        @Expose
        var lat: Any? = null

        @SerializedName("long")
        @Expose
        var long: Any? = null

        @SerializedName("distance")
        @Expose
        var distance: Any? = null
    }

}