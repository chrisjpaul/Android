package com.nexter.application.profile.videmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.campaign.models.CampaignListModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import com.nexter.application.profile.models.MycampaignModel
import kotlinx.coroutines.launch

class MyCampaignViewModel : ViewModel() {
    var campaignResponse: MutableLiveData<BaseResponse<MycampaignModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun campaignList() {
        campaignResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.myCampaignAPi()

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