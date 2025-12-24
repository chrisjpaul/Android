package com.nexter.application.posts.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import com.nexter.application.posts.models.CommentsListModel
import kotlinx.coroutines.launch

class CommentsListViewModel : ViewModel() {
    var postDetailResponse: MutableLiveData<BaseResponse<CommentsListModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun postDetail(id :String) {
        postDetailResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.commentListApi(id)

                if (response.code() == 200) {

                    postDetailResponse.value = BaseResponse.Success(response.body())
                } else {

                    postDetailResponse.value = BaseResponse.Error(response.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }


    }

}