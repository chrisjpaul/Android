package com.nexter.application.stories

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.campaign.models.CampaignListModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import kotlinx.coroutines.launch

class AllStoriesListViewModel: ViewModel() {
    var campaignResponse: MutableLiveData<BaseResponse<AllStoryModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun storiesList() {
        campaignResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.getStoriesListApi()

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