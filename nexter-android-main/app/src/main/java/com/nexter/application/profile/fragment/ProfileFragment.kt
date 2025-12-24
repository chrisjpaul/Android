package com.nexter.application.profile.fragment

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.nexter.application.Activities.DashboardActivity
import com.nexter.application.Activities.UpdateProfileActivity
import com.nexter.application.R
import com.nexter.application.campaign.MyCampaignAdapter
import com.nexter.application.common.Constant
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.profile.models.MycampaignModel
import com.nexter.application.profile.models.ProfileModel
import com.nexter.application.profile.videmodels.AddStoryViewModel
import com.nexter.application.profile.videmodels.MyCampaignViewModel
import com.nexter.application.profile.videmodels.ProfileViewModel
import com.nexter.application.stories.StoriesActivity
import kotlinx.android.synthetic.main.fragment_profile.*
import kotlinx.android.synthetic.main.signup_screen.*

class ProfileFragment(var dashboardActivity: DashboardActivity) : Fragment() {

    private lateinit var profileViewModel: ProfileViewModel
    private lateinit var campaignViewModel: MyCampaignViewModel
    private lateinit var addStoryViewModel: AddStoryViewModel

    lateinit var userprofileData: ProfileModel
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)

        initViews()

        setClicks()
        getCampaign()

        getProfile()

    }

    private fun initViews() {
        if (dashboardActivity.sharePref.getString(Constant.USERTYPE, "").equals("Guest")) {

            btn_story.visibility = View.GONE
            imgUpdateProfile.visibility = View.GONE
        }
    }

    private fun getCampaign() {


        campaignViewModel = ViewModelProvider(this)[MyCampaignViewModel::class.java]
        campaignViewModel.campaignList()

        campaignViewModel.campaignResponse.observe(dashboardActivity) {
            when (it) {
                is BaseResponse.Loading -> {
                    dashboardActivity.showProgress()
                }

                is BaseResponse.Success -> {
                    dashboardActivity.dismissProgress()
                    campaignsuccessResponse(it.data)
                }

                is BaseResponse.Error -> {
                }

                else -> {
                    dashboardActivity.dismissProgress()
                }
            }
        }

    }

    private fun campaignsuccessResponse(model: MycampaignModel?) {
        recyclerMyCampaignList.adapter =
            MyCampaignAdapter(dashboardActivity, model!!.userCompaigns!!)

    }

    private fun getProfile() {


        profileViewModel = ViewModelProvider(this)[ProfileViewModel::class.java]
        profileViewModel.userProfile()

        profileViewModel.profileResponse.observe(dashboardActivity) {
            when (it) {
                is BaseResponse.Loading -> {
                    dashboardActivity.showProgress()
                }

                is BaseResponse.Success -> {
                    dashboardActivity.dismissProgress()
                    successResponse(it.data)
                }

                is BaseResponse.Error -> {
                }

                else -> {
                    dashboardActivity.dismissProgress()
                }
            }
        }

    }

    private fun successResponse(data: ProfileModel?) {
        userprofileData = data!!
        txtName.text = data.data!!.name
        txtMail.text = data.data!!.email

        Glide.with(dashboardActivity).load(Constant.BASEURL + data.data!!.image)
            .centerCrop()

            .error(R.drawable.dummy_user)
            .into(imgUser)

    }

    private fun setClicks() {

        btn_story.setOnClickListener {
            addStoryDialog()


        }

        btnAllStory.setOnClickListener {

            dashboardActivity.passIntentToNextActivity(
                dashboardActivity,
                StoriesActivity::class.java,
                ""
            )
        }

        imgUpdateProfile.setOnClickListener {


            dashboardActivity.passIntentWithModel(
                dashboardActivity,
                UpdateProfileActivity::class.java,
                userprofileData
            )
        }
    }

    private fun addStoryDialog() {
        val dialog = Dialog(dashboardActivity)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(true)
        dialog.setContentView(R.layout.add_story_dialog)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.show()


        val edtAddStory: EditText = dialog.findViewById(R.id.edtAddStory)
        val txtAdd: TextView = dialog.findViewById(R.id.txtAdd)
        val txtCancel: TextView = dialog.findViewById(R.id.txtCancel)

        txtCancel.setOnClickListener {
            dialog.cancel()
        }
        txtAdd.setOnClickListener {


            if (edtAddStory.text.toString() == "") {
                dashboardActivity.ToastMsg("Enter story description...")
            } else {
                addStoryApi(edtAddStory.text.toString(), dialog)

            }
        }
    }

    private fun addStoryApi(storyText: String, dialog: Dialog) {
        addStoryViewModel = ViewModelProvider(this)[AddStoryViewModel::class.java]
        addStoryViewModel.addStory(storyText)

        addStoryViewModel.addStoryResponse.observe(dashboardActivity) {
            when (it) {
                is BaseResponse.Loading -> {
                    dashboardActivity.showProgress()

                }

                is BaseResponse.Success -> {
                    dialog.dismiss()
                    dashboardActivity.dismissProgress()

                    dashboardActivity.ToastMsg("Story Added")

                }

                is BaseResponse.Error -> {
                    dialog.dismiss()
                }

                else -> {
                    dialog.dismiss()
                    dashboardActivity.dismissProgress()
                }
            }
        }


    }

}