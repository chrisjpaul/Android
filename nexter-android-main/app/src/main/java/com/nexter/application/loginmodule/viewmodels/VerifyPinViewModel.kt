package com.nexter.application.loginmodule.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.loginmodule.models.VerifyPinModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import kotlinx.coroutines.launch

class VerifyPinViewModel : ViewModel() {
    var forgotResponse: MutableLiveData<BaseResponse<VerifyPinModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun verifyPin(
        email: String,token:String
    ) {
        forgotResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.verifyPin(email,token)

                if (response.code() == 200) {

                    forgotResponse.value = BaseResponse.Success(response.body())
                } else {

                    forgotResponse.value = BaseResponse.Error(response.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }



    }

}