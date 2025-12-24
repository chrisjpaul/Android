package com.nexter.application.donationmodule

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.nexter.application.R
import com.nexter.application.campaign.models.CampaignDetailModel
import com.nexter.application.common.Constant
import kotlinx.android.synthetic.main.fragment_add_amount.*

class AddAmountFragment(
    var paymentActivity: PaymentActivity,
    var campaignDetailModel: CampaignDetailModel
) : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_add_amount, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setClicks()
        setDetail()
    }

    private fun setDetail() {


        Glide.with(paymentActivity).load(
            Constant.BASEURL+
            campaignDetailModel.data!!.image
        )
            .centerCrop()

            .error(R.drawable.dummy_user)
            .into(imgUser)

        txtName.text = campaignDetailModel.data!!.user!!.name
    }

    private fun setClicks() {

        imgBack.setOnClickListener {

            paymentActivity.finish()
        }

        txtPay.setOnClickListener {

            if (Validation()) {

                val intent = Intent(paymentActivity, PaymentActivity::class.java)
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                intent.putExtra("extra", "pay_amount")
                intent.putExtra("camp_id", campaignDetailModel.data!!.id.toString())
                intent.putExtra("amount", edtAmount.text.toString())

                startActivity(intent)

                /*paymentActivity.passIntentToNextActivity(
                    paymentActivity,
                    PaymentActivity::class.java,
                    "pay_amount"
                )*/
            }

        }


    }

    private fun Validation(): Boolean {


        if (edtAmount.text.toString().equals("")) {

            paymentActivity.ToastMsg("Please enter amount")
            return false
        }

        return true
    }


}