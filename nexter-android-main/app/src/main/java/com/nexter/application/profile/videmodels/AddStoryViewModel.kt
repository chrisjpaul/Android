package com.nexter.application.profile.videmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import com.nexter.application.posts.models.CommentModel
import com.nexter.application.profile.models.AddStoryModel
import kotlinx.coroutines.launch

class AddStoryViewModel : ViewModel() {
    var addStoryResponse: MutableLiveData<BaseResponse<AddStoryModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun addStory(msg :String) {
        addStoryResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.addStory(msg)

                if (response.code() == 200) {

                    addStoryResponse.value = BaseResponse.Success(response.body())
                } else {

                    addStoryResponse.value = BaseResponse.Error(response.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }


    }

}