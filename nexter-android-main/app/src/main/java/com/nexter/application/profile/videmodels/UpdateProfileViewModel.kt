package com.nexter.application.profile.videmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import com.nexter.application.profile.models.ProfileModel
import kotlinx.coroutines.launch
import okhttp3.MultipartBody

class UpdateProfileViewModel : ViewModel() {
    var updateProfileResponse: MutableLiveData<BaseResponse<ProfileModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun updateProfile(
        fname: String,
        lname: String,
        image: MultipartBody.Part,
        id: String
    ) {
        updateProfileResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.updateProfile(fname, lname, image, id)

                if (response.code() == 200) {

                    updateProfileResponse.value = BaseResponse.Success(response.body())
                } else {

                    updateProfileResponse.value = BaseResponse.Error(response.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }


    }

}