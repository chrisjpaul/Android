package com.nexter.application.donationmodule.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.campaign.models.CampaignDetailModel
import com.nexter.application.donationmodule.models.AddcardModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import kotlinx.coroutines.launch

class AddCardViewModel : ViewModel() {
    var adCardResponse: MutableLiveData<BaseResponse<AddcardModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun addCardApi(
        cardNo: String,
        expiryM: String,
        expiryYear: String,
        cvvNo: String,
        amount: String,
        camp_id: String,
    ) {
        adCardResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response =
                    userRepo.addCardApi(cardNo, expiryM, expiryYear, cvvNo, amount, camp_id)

                if (response.code() == 200) {

                    adCardResponse.value = BaseResponse.Success(response.body())
                } else {

                    adCardResponse.value = BaseResponse.Error(response.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }


    }

}