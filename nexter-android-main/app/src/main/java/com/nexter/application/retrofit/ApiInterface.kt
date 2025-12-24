package com.nexter.application.retrofit

import CommunityModel
import com.nexter.application.campaign.AddCampModel
import com.nexter.application.campaign.models.CampaignDetailModel
import com.nexter.application.campaign.models.CampaignListModel
import com.nexter.application.campaign.models.SearchCampModel
import com.nexter.application.donationmodule.models.AddcardModel
import com.nexter.application.donationmodule.models.CampainReportModel
import com.nexter.application.donationmodule.models.Craete_CardToken
import com.nexter.application.donationmodule.models.postPaymentModel
import com.nexter.application.loginmodule.models.*
import com.nexter.application.loginmodule.viewmodels.ForgotModel
import com.nexter.application.posts.models.CommentModel
import com.nexter.application.posts.models.CommentsListModel
import com.nexter.application.posts.models.DeleteAccountModel
import com.nexter.application.posts.models.NewPostsModel
import com.nexter.application.posts.models.PostsModel
import com.nexter.application.profile.models.AddStoryModel
import com.nexter.application.profile.models.MycampaignModel
import com.nexter.application.profile.models.ProfileModel
import com.nexter.application.stories.AllStoryModel
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.*

interface ApiInterface {

    @GET("api/profile")
    suspend fun userProfile(): Response<ProfileModel>

    @GET("api/userCampaign")
    suspend fun getMyCampain(): Response<MycampaignModel>

    @Headers(
        "Accept: application/json", "Content-Type: application/json", "Platform: android"
    )
    @GET("api/post_comment_list/{id}")
    suspend fun postcommentList(
        @Path("id") id: String?,
    ): Response<CommentsListModel>


    @GET("api/campaign/{id}")
    suspend fun campaignDetail(
        @Path("id") id: String?
    ): Response<CampaignDetailModel>


    @GET("api/nearbycommunity/{lat}/{long}/?page=1")
    suspend fun homeCommunity(

        @Path("lat") lat: String?, @Path("long") long: String?
    ): Response<CommunityModel>

    @GET("api/posts")
    suspend fun postsList(): Response<PostsModel>


    @GET("api/campaign")
    suspend fun campaignList(): Response<CampaignListModel>

    @Multipart
    @POST("api/register")
    suspend fun registerUser(
        @Part("first_name") first_name: RequestBody?,
        @Part("last_name") last_name: RequestBody?,
        @Part("email") email: RequestBody?,
        @Part("device_token") device_token: RequestBody?,
        @Part("password") password: RequestBody?,
        @Part("password_confirmation") password_confirmation: RequestBody?,
        @Part("stripe_id") stripe_id: RequestBody?
    ): Response<RegisterModel>


    @Multipart
    @POST("api/change-password")
    suspend fun changePassword(
        @Part("old_password") old_password: RequestBody?,
        @Part("new_password") new_password: RequestBody?,
        @Part("confirm_password") confirm_password: RequestBody?,
    ): Response<CommentModel>


    @POST("api/delete-account")
    suspend fun deleteAccount(): Response<DeleteAccountModel>


    @POST("api/guestlogin")
    suspend fun loginGuest(): Response<LoginModel>

    @Multipart
    @POST("api/save_stripe_id")
    suspend fun addStripeId(

        @Part("stripe_id") stripeId: RequestBody?,


        ): Response<AddStripeModel>

    @Multipart
    @POST("api/login")
    suspend fun loginUser(
        @Part("email") email: RequestBody?,
        @Part("password") password: RequestBody?,
        @Part("device_token") device_token: RequestBody?,
    ): Response<LoginModel>

    @Multipart
    @POST("api/postPaymentStripe")
    suspend fun addCardApi(
        @Part("card_no") card_no: RequestBody?,
        @Part("ccExpiryMonth") ccExpiryMonth: RequestBody?,
        @Part("ccExpiryYear") ccExpiryYear: RequestBody?,
        @Part("cvvNumber") cvvNumber: RequestBody?,
        @Part("amount") amount: RequestBody?,
        @Part("campaign_id") campaign_id: RequestBody?,
    ): Response<AddcardModel>


    @Multipart
    @POST("api/post_comment")
    suspend fun sendComment(
        @Part("comment") comment: RequestBody?,
        @Part("post_id") post_id: RequestBody?,
        @Part("name") name: RequestBody?,
        @Part("commentable_id") commentable_id: RequestBody?,
        @Part("status") status: RequestBody?
    ): Response<NewPostsModel>

    @Multipart
    @POST("api/stories")
    suspend fun addStory(
        @Part("message") message: RequestBody?
    ): Response<AddStoryModel>


    @Multipart
    @POST("api/comment")
    suspend fun postDetail(
        @Part("id") id: RequestBody?
    ): Response<CommentsListModel>

    @Multipart
    @POST("api/forgot-password")
    suspend fun forgotPassword(
        @Part("email") email: RequestBody?
    ): Response<ForgotModel>


    @Multipart
    @POST("api/verify/pin")
    suspend fun verifyPin(
        @Part("email") email: RequestBody?, @Part("token") token: RequestBody?
    ): Response<VerifyPinModel>


    @Multipart
    @POST("api/reset-password")
    suspend fun resetPassword(
        @Part("email") email: RequestBody?,
        @Part("password") password: RequestBody?,
        @Part("password_confirmation") password_confirmation: RequestBody?
    ): Response<ResetPassModel>


    @Multipart
    @POST("api/profile_edit")
    suspend fun updateProfile(
        @Part("first_name") first_name: RequestBody?,
        @Part("last_name") last_name: RequestBody?,
        @Part file: MultipartBody.Part,
        @Part("id") id: RequestBody?,
    ): Response<ProfileModel>


    @POST("tokens")
    fun createCardInterface(
        @Query("card[number]") cardNumber: String,
        @Query("card[exp_month]") expMonth: String,
        @Query("card[exp_year]") expYear: String,
        @Query("card[cvc]") cvc: String
    ): Call<Craete_CardToken>


    @Multipart
    @POST("api/campaign")
    suspend fun addCampAPi(
        @Part("title") title: RequestBody?,
        @Part("description") description: RequestBody?,
        @Part("address") address: RequestBody?,
        @Part("city") city: RequestBody?,
        @Part("country") country: RequestBody?,
        @Part("zipcode") zipcode: RequestBody?,
        @Part("lat") lat: RequestBody?,
        @Part("long") long: RequestBody?,
        @Part("amount") amount: RequestBody?,
        @Part("start_date") start_date: RequestBody?,
        @Part("last_date") last_date: RequestBody?,
        @Part("status") status: RequestBody?,
        @Part file: MultipartBody.Part,
        @Part("campaign_for") campaign_for: RequestBody?
    ): Response<AddCampModel>

    @GET("api/searchCampaign/{q}")
    suspend fun searchCampaignApi(
        @Path("q") q: String?,
    ): Response<SearchCampModel>


    @GET("api/stories")
    suspend fun getStories(): Response<AllStoryModel>

    @POST("api/postPaymentStripe")
    fun postPaymentInterface(@Body hashMap: HashMap<String, Any>): Call<postPaymentModel>

    @POST("api/campaign_report")

   suspend fun companionReportInterface(@Body hashMap: HashMap<String, Any>):Response<CampainReportModel>
}
