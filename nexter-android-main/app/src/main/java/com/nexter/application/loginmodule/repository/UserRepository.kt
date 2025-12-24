package com.nexter.application.loginmodule.repository

import CommunityModel
import com.nexter.application.campaign.AddCampModel
import com.nexter.application.campaign.models.CampaignDetailModel
import com.nexter.application.campaign.models.CampaignListModel
import com.nexter.application.campaign.models.SearchCampModel
import com.nexter.application.donationmodule.models.AddcardModel
import com.nexter.application.donationmodule.models.CampainReportModel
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
import com.nexter.application.retrofit.RetrofitUtils
import com.nexter.application.retrofit.UserNetwork
import com.nexter.application.stories.AllStoryModel
import okhttp3.MultipartBody
import retrofit2.Response

class UserRepository {


    suspend fun forgotPassword(email: String): Response<ForgotModel> {
        return UserNetwork.retrofit.forgotPassword(RetrofitUtils.stringToRequestBody(email))
    }

    suspend fun verifyPin(
        email: String, token: String
    ): Response<VerifyPinModel> {
        return UserNetwork.retrofit.verifyPin(

            RetrofitUtils.stringToRequestBody(email), RetrofitUtils.stringToRequestBody(token)
        )
    }


    suspend fun resetpass(
        email: String, password: String, confrmpass: String
    ): Response<ResetPassModel> {
        return UserNetwork.retrofit.resetPassword(

            RetrofitUtils.stringToRequestBody(email),
            RetrofitUtils.stringToRequestBody(password),
            RetrofitUtils.stringToRequestBody(confrmpass)
        )
    }

    suspend fun campaignDetailApi(
        id: String
    ): Response<CampaignDetailModel> {
        return UserNetwork.retrofit.campaignDetail(

            id
        )
    }

    suspend fun addCardApi(
        cardNo: String,
        expiryM: String,
        expiryYear: String,
        cvvNo: String,
        amount: String,
        camp_id: String,
    ): Response<AddcardModel> {
        return UserNetwork.retrofit.addCardApi(

            RetrofitUtils.stringToRequestBody(cardNo),
            RetrofitUtils.stringToRequestBody(expiryM),
            RetrofitUtils.stringToRequestBody(expiryYear),
            RetrofitUtils.stringToRequestBody(cvvNo),
            RetrofitUtils.stringToRequestBody(amount),
            RetrofitUtils.stringToRequestBody(camp_id),
        )
    }


    suspend fun commentApi(
        comment: String, postId: String, name: String, commentable_id: String
    ): Response<NewPostsModel> {
        return UserNetwork.retrofit.sendComment(

            RetrofitUtils.stringToRequestBody(comment),
            RetrofitUtils.stringToRequestBody(postId),
            RetrofitUtils.stringToRequestBody(name),
            RetrofitUtils.stringToRequestBody(commentable_id),
            RetrofitUtils.stringToRequestBody("0"),
        )
    }


    suspend fun addStory(
        comment: String
    ): Response<AddStoryModel> {
        return UserNetwork.retrofit.addStory(

            RetrofitUtils.stringToRequestBody(comment)
        )
    }


    suspend fun myCampaignAPi(
    ): Response<MycampaignModel> {
        return UserNetwork.retrofit.getMyCampain(

        )
    }


    suspend fun commentListApi(
        id: String
    ): Response<CommentsListModel> {
        return UserNetwork.retrofit.postcommentList(
            id
        )
    }

    suspend fun registerUser(
        name: String,
        email: String,
        password: String,
        stripe_id: String
    ): Response<RegisterModel> {
        return UserNetwork.retrofit.registerUser(
            RetrofitUtils.stringToRequestBody(name),
            RetrofitUtils.stringToRequestBody(""),
            RetrofitUtils.stringToRequestBody(email),
            RetrofitUtils.stringToRequestBody("xyzzz"),
            RetrofitUtils.stringToRequestBody(password),
            RetrofitUtils.stringToRequestBody(password),
            RetrofitUtils.stringToRequestBody(stripe_id)
        )
    }

    suspend fun changePassword(
        old_password: String,
        new_password: String,
        confirm_password: String,
    ): Response<CommentModel> {
        return UserNetwork.retrofit.changePassword(
            RetrofitUtils.stringToRequestBody(old_password),
            RetrofitUtils.stringToRequestBody(new_password),
            RetrofitUtils.stringToRequestBody(confirm_password),

        )
    }
    suspend fun deleteAccount(): Response<DeleteAccountModel> {
        return UserNetwork.retrofit.deleteAccount()
    }


    suspend fun loginUser(
        email: String,
        password: String, token: String
    ): Response<LoginModel> {
        return UserNetwork.retrofit.loginUser(

            RetrofitUtils.stringToRequestBody(email),
            RetrofitUtils.stringToRequestBody(password),
            RetrofitUtils.stringToRequestBody(token)

        )
    }

    suspend fun addStripe(id: String): Response<AddStripeModel> {
        return UserNetwork.retrofit.addStripeId(
            RetrofitUtils.stringToRequestBody(id),
        )
    }


    suspend fun guestUser(

    ): Response<LoginModel> {
        return UserNetwork.retrofit.loginGuest(


        )
    }

    suspend fun updateProfile(
        fname: String,
        lname: String,
        image: MultipartBody.Part,
        id: String
    ): Response<ProfileModel> {
        return UserNetwork.retrofit.updateProfile(

            RetrofitUtils.stringToRequestBody(fname),
            RetrofitUtils.stringToRequestBody(lname), image,
            RetrofitUtils.stringToRequestBody(id),
        )
    }

    suspend fun userProfile(): Response<ProfileModel> {
        return UserNetwork.retrofit.userProfile()
    }

    suspend fun communityApi(lat: String, long: String): Response<CommunityModel> {
        return UserNetwork.retrofit.homeCommunity(lat, long)
    }

    suspend fun searchCampApi(path: String): Response<SearchCampModel> {
        return UserNetwork.retrofit.searchCampaignApi(path)
    }

    suspend fun postsApi(): Response<PostsModel> {
        return UserNetwork.retrofit.postsList()
    }

    suspend fun campaignListApi(): Response<CampaignListModel> {
        return UserNetwork.retrofit.campaignList()
    }

    suspend fun getStoriesListApi(): Response<AllStoryModel> {
        return UserNetwork.retrofit.getStories()
    }

    suspend fun addCamp(title: String, desc: String, amount: String, currentdate: String, enddate: String, image: MultipartBody.Part, campaign_for: String, strLat: String, strLng: String): Response<AddCampModel> {
        return UserNetwork.retrofit.addCampAPi(

            RetrofitUtils.stringToRequestBody(title),
            RetrofitUtils.stringToRequestBody(desc),
            RetrofitUtils.stringToRequestBody(""),
            RetrofitUtils.stringToRequestBody(""),
            RetrofitUtils.stringToRequestBody(""),
            RetrofitUtils.stringToRequestBody(""),
            RetrofitUtils.stringToRequestBody(strLat),
            RetrofitUtils.stringToRequestBody(strLng),
            RetrofitUtils.stringToRequestBody(amount),
            RetrofitUtils.stringToRequestBody(currentdate),
            RetrofitUtils.stringToRequestBody(enddate),
            RetrofitUtils.stringToRequestBody("0"),
            image,
            RetrofitUtils.stringToRequestBody(campaign_for)
        )
    }

    suspend fun reportCompanionRepo(hashMap: HashMap<String,Any>) : Response<CampainReportModel>{
        return UserNetwork.retrofit.companionReportInterface(hashMap)

    }

}