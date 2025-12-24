package com.nexter.application.campaign.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.campaign.AddCampModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import kotlinx.coroutines.launch
import okhttp3.MultipartBody

class AddCampaignViewModel : ViewModel() {
    var addCampResponse: MutableLiveData<BaseResponse<AddCampModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun addCampAPi(
        title: String,
        desc: String,
        amount: String,
        currendate: String,
        enddate: String,
        image: MultipartBody.Part,campaign_for:String,strLat:String,strLng:String
    ) {
        addCampResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.addCamp(title, desc, amount, currendate, enddate, image,campaign_for,strLat,strLng)

                if (response.code() == 200) {

                    addCampResponse.value = BaseResponse.Success(response.body())
                } else {

                    addCampResponse.value = BaseResponse.Error(response.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }


    }

}