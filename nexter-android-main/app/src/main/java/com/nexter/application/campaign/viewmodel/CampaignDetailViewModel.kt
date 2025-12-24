package com.nexter.application.campaign.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.campaign.models.CampaignDetailModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import kotlinx.coroutines.launch

class CampaignDetailViewModel : ViewModel() {
    var campaignResponse: MutableLiveData<BaseResponse<CampaignDetailModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun campaignDetail(id: String) {
        campaignResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.campaignDetailApi(id)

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