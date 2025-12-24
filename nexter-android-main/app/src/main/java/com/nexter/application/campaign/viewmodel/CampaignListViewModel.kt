package com.nexter.application.campaign.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.campaign.models.CampaignListModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import com.nexter.application.posts.models.PostsModel
import kotlinx.coroutines.launch

class CampaignListViewModel : ViewModel() {
    var campaignResponse: MutableLiveData<BaseResponse<CampaignListModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun campaignList() {
        campaignResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.campaignListApi()

                if (response.code() == 200) {

                    campaignResponse.value = BaseResponse.Success(response.body())
                } else {

                    campaignResponse.value = BaseResponse.Error(response.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }


    }

}