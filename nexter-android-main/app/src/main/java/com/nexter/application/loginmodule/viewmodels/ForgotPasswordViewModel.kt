package com.nexter.application.loginmodule.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.loginmodule.ForgotPasswordActivity
import com.nexter.application.loginmodule.SignupActivity
import com.nexter.application.loginmodule.models.LoginModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import com.nexter.application.retrofit.UserNetwork
import kotlinx.coroutines.launch

class ForgotPasswordViewModel: ViewModel() {
    var forgotResponse: MutableLiveData<BaseResponse<ForgotModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun forgotPassword(
        email: String
    ) {
        forgotResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.forgotPassword(email)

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