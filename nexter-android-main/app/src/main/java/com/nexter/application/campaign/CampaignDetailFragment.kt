package com.nexter.application.campaign

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.nexter.application.R
import com.nexter.application.campaign.models.CampaignDetailModel
import com.nexter.application.campaign.viewmodel.CampaignDetailViewModel
import com.nexter.application.common.Constant
import com.nexter.application.donationmodule.PaymentActivity
import com.nexter.application.donationmodule.viewmodels.ReportCompanionViewModel
import com.nexter.application.loginmodule.repository.BaseResponse
import kotlinx.android.synthetic.main.fragment_campaign_detail.fundProgress
import kotlinx.android.synthetic.main.fragment_campaign_detail.imgBack
import kotlinx.android.synthetic.main.fragment_campaign_detail.imgCamp
import kotlinx.android.synthetic.main.fragment_campaign_detail.reportImage
import kotlinx.android.synthetic.main.fragment_campaign_detail.txtAmount
import kotlinx.android.synthetic.main.fragment_campaign_detail.txtByUser
import kotlinx.android.synthetic.main.fragment_campaign_detail.txtDesc
import kotlinx.android.synthetic.main.fragment_campaign_detail.txtDonate
import kotlinx.android.synthetic.main.fragment_campaign_detail.txtHead
import java.text.DecimalFormat
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.roundToInt

class CampaignDetailFragment(var campaignMainActivity: CampaignMainActivity, var camp_id: String?) :
    Fragment() {
    private lateinit var campaignViewModel: CampaignDetailViewModel
    private lateinit var reportCamViewModel: ReportCompanionViewModel
    lateinit var campDetail: CampaignDetailModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_campaign_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setClicks()

        getDetail(camp_id!!)
    }

    private fun setClicks() {

        imgBack.setOnClickListener {
            campaignMainActivity.finish()
        }

        txtDonate.setOnClickListener {

//            if (campaignMainActivity.sharePref.getString(Constant.USERTYPE, "").equals("Guest")) {
//                campaignMainActivity.commonAlertDialog("If you want to add a campaign, you need to register / login in our application")
//            } else {

            var intent = Intent(context, PaymentActivity::class.java)

            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            intent.putExtra("extra", "from_donate")

            intent.putExtra("model", campDetail)

            startActivity(intent)
        }


        /* campaignMainActivity.passIntentToNextActivity(
             campaignMainActivity,
             PaymentActivity::class.java,
             "from_donate"
         )*/

        reportImage.setOnClickListener {
            reportCampain()
        }

    }

    private fun reportCampain() {
        reportCamViewModel = ViewModelProvider(this)[ReportCompanionViewModel::class.java]

        var hashMap = HashMap<String, Any>()
        hashMap["id"] = camp_id ?: ""

        reportCamViewModel.reportCampAPi(hashMap)

        reportCamViewModel.reportComResponse.observe(campaignMainActivity) {
            when (it) {
                is BaseResponse.Loading -> {
                    campaignMainActivity.showProgress()
                }

                is BaseResponse.Success -> {
                    campaignMainActivity.dismissProgress()
                    Toast.makeText(requireContext(), it.data?.message, Toast.LENGTH_SHORT).show()
                }

                is BaseResponse.Error -> {
                }

                else -> {
                    campaignMainActivity.dismissProgress()
                }

            }
        }
    }


    private fun getDetail(id: String) {


        campaignViewModel = ViewModelProvider(this)[CampaignDetailViewModel::class.java]
        campaignViewModel.campaignDetail(id)

        campaignViewModel.campaignResponse.observe(campaignMainActivity) {
            when (it) {
                is BaseResponse.Loading -> {
                    campaignMainActivity.showProgress()
                }

                is BaseResponse.Success -> {
                    campaignMainActivity.dismissProgress()
                    successResponse(it.data)
                }

                is BaseResponse.Error -> {
                }

                else -> {
                    campaignMainActivity.dismissProgress()
                }
            }
        }

    }

    private fun successResponse(data: CampaignDetailModel?) {

        campDetail = data!!

        val longval = data.data!!.amount!!.toLong()

        val formatter = NumberFormat.getInstance(Locale.US) as DecimalFormat
        formatter.applyPattern("#,###,###,###")
        val formattedString: String = formatter.format(longval)

        //setting text after format to EditText

        //setting text after format to EditText
        txtAmount.text = "$" + formattedString


        txtHead.text = data.data!!.slug
        txtByUser.text = "By :" + data.data!!.user!!.name
//        txtAmount.text = "$" + data.data!!.amount
        txtHead.text = data.data!!.slug
        txtDesc.text = data.data!!.description

        Glide.with(campaignMainActivity).load(Constant.BASEURL + data.data!!.image)
            .fitCenter()
            .into(imgCamp)

        fundProgress.progress = (data.data!!.receivedPercentage as Double).roundToInt()

    }


}