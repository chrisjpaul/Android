package com.nexter.application.loginmodule.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.loginmodule.models.ResetPassModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import kotlinx.coroutines.launch

class ResetPasswordViewModel : ViewModel() {
    var forgotResponse: MutableLiveData<BaseResponse<ResetPassModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun resetPass(
        email: String, pass: String, confirm: String
    ) {
        forgotResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.resetpass(email, pass, confirm)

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