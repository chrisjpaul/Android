package com.nexter.application.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.nexter.application.R
import com.nexter.application.campaign.CampaignMainActivity
import com.nexter.application.common.Constant
import kotlinx.android.synthetic.main.fragment_community_detail.*

class CommunityDetailFragment(
    var campaignMainActivity: CampaignMainActivity,
    var userCompaign: CommunityModel.UserCompaign
) : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_community_detail, container, false)
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        txtHead.text = userCompaign.title
        txtDesc.text = userCompaign.description
        txtAddress.text = userCompaign.address

        Glide.with(campaignMainActivity).load(Constant.BASEURL+userCompaign.image)
            .centerCrop()

            .error(R.drawable.img_camp_dummy)
            .into(imgCamp)

        imgBack.setOnClickListener {
            campaignMainActivity.finish()

        }

    }
}