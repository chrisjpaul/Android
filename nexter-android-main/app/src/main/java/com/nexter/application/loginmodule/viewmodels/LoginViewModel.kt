package com.nexter.application.loginmodule.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.loginmodule.LoginActivity
import com.nexter.application.loginmodule.SignupActivity
import com.nexter.application.loginmodule.models.LoginModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import com.nexter.application.retrofit.UserNetwork
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    var loginResponse: MutableLiveData<BaseResponse<LoginModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun loginUser(
        email: String,
        password: String,token:String
    ) {
        loginResponse.value=null
        loginResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.loginUser(email, password, token)

                if (response.code() == 200) {
                    loginResponse.value=null

                    loginResponse.value = BaseResponse.Success(response.body())
                } else {
                    loginResponse.value=null

                    loginResponse.value = BaseResponse.Error(response.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }



    }

}