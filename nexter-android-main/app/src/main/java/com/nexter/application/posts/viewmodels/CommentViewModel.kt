package com.nexter.application.posts.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import com.nexter.application.posts.models.CommentModel
import com.nexter.application.posts.models.NewPostsModel
import com.nexter.application.posts.models.PostsModel
import kotlinx.coroutines.launch

class CommentViewModel : ViewModel() {
    var commentResponse: MutableLiveData<BaseResponse<NewPostsModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun commentSend(comment :String,postId:String,name:String,commentable_id:String) {
        commentResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.commentApi(comment,postId,name,commentable_id)

                if (response.code() == 200) {

                    commentResponse.value = BaseResponse.Success(response.body())
                } else {

                    commentResponse.value = BaseResponse.Error(response.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }


    }

}