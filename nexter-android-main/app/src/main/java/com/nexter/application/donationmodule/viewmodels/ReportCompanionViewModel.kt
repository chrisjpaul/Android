package com.nexter.application.donationmodule.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexter.application.donationmodule.models.CampainReportModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.repository.UserRepository
import kotlinx.coroutines.launch

class ReportCompanionViewModel : ViewModel() {

    var reportComResponse: MutableLiveData<BaseResponse<CampainReportModel>?> = MutableLiveData()
    val userRepo = UserRepository()

    fun reportCampAPi(hashMap: HashMap<String, Any>) {
        reportComResponse.value = BaseResponse.Loading()


        viewModelScope.launch {
            try {
                val response = userRepo.reportCompanionRepo(hashMap)

                if (response.code() == 200) {

                    reportComResponse.value = BaseResponse.Success(response.body())
                } else {

                    reportComResponse.value = BaseResponse.Error(response.message())
                }

            } catch (ae: Exception) {
                ae.printStackTrace()
            }


        }


    }

}