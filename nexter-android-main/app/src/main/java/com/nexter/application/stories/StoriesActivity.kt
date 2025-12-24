package com.nexter.application.stories

import android.os.Bundle
import com.nexter.application.Activities.BaseActivity
import com.nexter.application.R
import com.nexter.application.campaign.viewmodel.CampaignListViewModel
import kotlinx.android.synthetic.main.activity_stories.*

class StoriesActivity : BaseActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stories)

        firstView()
        setClicks()
    }

    private fun setClicks() {
        imgBack.setOnClickListener {

            finish()
        }
    }

    private fun firstView() {
        replaceFragment(StoriesFragment(this),R.id.frameStoryList,false,true,null)

    }
}