package com.nexter.application.loginmodule.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import com.nexter.application.posts.models.CommentModel
import com.nexter.application.posts.models.DeleteAccountModel
import kotlinx.coroutines.launch

class DeleteAccountViewModel : ViewModel() {
    val successReponse: MutableLiveData<BaseResponse<DeleteAccountModel>> = MutableLiveData()

    val userRepo = UserRepository()

    fun deleteAccount() {
        successReponse.value = BaseResponse.Loading()
        viewModelScope.launch {
            try{
                val response = userRepo.deleteAccount()
                if (response?.code() == 200) {
                    successReponse.value = BaseResponse.Success(response.body())
                }
                else {
                    successReponse.value = BaseResponse.Error(response?.message())
                }
            } catch (ae: Exception) {
                ae.printStackTrace()
            }
        }
    }
}