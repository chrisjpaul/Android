package com.nexter.application.viewmodels

import CommunityModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.loginmodule.models.LoginModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import kotlinx.coroutines.launch

class CommunityViewModel : ViewModel() {
    var communityResponse: MutableLiveData<BaseResponse<CommunityModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun homeCommunity(lat:String,lng:String) {
        communityResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.communityApi(lat,lng)

                if (response.code() == 200) {

                    communityResponse.value = BaseResponse.Success(response.body())
                } else {

                    communityResponse.value = BaseResponse.Error(response.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }


    }

}