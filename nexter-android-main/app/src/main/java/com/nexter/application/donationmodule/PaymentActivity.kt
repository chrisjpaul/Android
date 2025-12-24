package com.nexter.application.donationmodule

import android.os.Bundle
import com.nexter.application.Activities.BaseActivity
import com.nexter.application.R
import com.nexter.application.campaign.models.CampaignDetailModel

class PaymentActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        firstView()
    }

    private fun firstView() {

        if (intent.getStringExtra("extra").equals("from_donate"))
        {
            replaceFragment(AddAmountFragment(this,intent.getSerializableExtra("model") as CampaignDetailModel),R.id.framePayment,false,true,null)

        }
        else if (intent.getStringExtra("extra").equals("pay_amount"))
        {
            replaceFragment(AddCardDetailFragment(this,intent.getStringExtra("amount"),intent.getStringExtra("camp_id")),R.id.framePayment,false,true,null)


        }
    }
}