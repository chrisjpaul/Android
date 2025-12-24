package com.nexter.application.loginmodule.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.JsonElement
import com.nexter.application.loginmodule.SignupActivity
import com.nexter.application.loginmodule.models.RegisterModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import com.nexter.application.retrofit.RetrofitUtils
import com.nexter.application.retrofit.UserNetwork
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Response

class RegisterViewModel : ViewModel() {
    val successReponse: MutableLiveData<BaseResponse<RegisterModel>> = MutableLiveData()

    val userRepo = UserRepository()

    fun registerUser(
        name: String,
        email: String,
        password: String,
        stripe_id:String
        ) {


        successReponse.value = BaseResponse.Loading()

        viewModelScope.launch {
            try {
                val response = userRepo.registerUser(name, email, password,stripe_id)

                if (response?.code() == 200) {
                    successReponse.value = BaseResponse.Success(response.body())
                } else {
                    successReponse.value = BaseResponse.Error(response?.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }


    }


}