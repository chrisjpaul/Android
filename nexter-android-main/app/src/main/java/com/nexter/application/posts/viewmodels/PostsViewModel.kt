package com.nexter.application.posts.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import com.nexter.application.posts.models.PostsModel
import kotlinx.coroutines.launch

class PostsViewModel : ViewModel() {
    var postResponse: MutableLiveData<BaseResponse<PostsModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun postsList() {
        postResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.postsApi()

                if (response.code() == 200) {

                    postResponse.value = BaseResponse.Success(response.body())
                } else {

                    postResponse.value = BaseResponse.Error(response.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }


    }

}