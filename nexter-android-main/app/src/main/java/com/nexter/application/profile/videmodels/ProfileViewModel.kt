package com.nexter.application.profile.videmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import com.nexter.application.profile.models.ProfileModel
import kotlinx.coroutines.launch

class ProfileViewModel:ViewModel() {

    var profileResponse:MutableLiveData<BaseResponse<ProfileModel>> = MutableLiveData()

    val userRepo = UserRepository()

    fun userProfile() {
        profileResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.userProfile()

                if (response.code() == 200) {

                    profileResponse.value = BaseResponse.Success(response.body())
                } else {

                    profileResponse.value = BaseResponse.Error(response.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }



    }

}