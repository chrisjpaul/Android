package com.nexter.application.campaign

import CommunityModel
import android.os.Bundle
import com.nexter.application.Activities.BaseActivity
import com.nexter.application.R
import com.nexter.application.fragments.CommunityDetailFragment

class CampaignMainActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_campaign_main)

        firstView()

    }

    private fun firstView() {

        if (intent.getStringExtra("extra").equals("from_list")) {
            var camp_id = intent.getStringExtra("camp_id")

            replaceFragment(
                CampaignDetailFragment(this, camp_id),
                R.id.frameCampaign,
                false,
                true,
                null
            )

        } else {


            replaceFragment(
                CommunityDetailFragment(
                    this,
                    intent.getSerializableExtra("model") as CommunityModel.UserCompaign
                ), R.id.frameCampaign, false, true, null
            )


//            replaceFragment(AddCampaignFragment(this),R.id.frameCampaign,false,true,null)

        }
    }
}